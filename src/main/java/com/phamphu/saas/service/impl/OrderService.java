package com.phamphu.saas.service.impl;

import com.phamphu.saas.configuration.PointConstants;
import com.phamphu.saas.dto.internal.PreparedOrder;
import com.phamphu.saas.dto.internal.PreparedOrderItem;
import com.phamphu.saas.dto.request.CreateOrderItemRequest;
import com.phamphu.saas.dto.request.CreateOrderRequest;
import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.enums.PaymentType;
import com.phamphu.saas.exception.InValidException;
import com.phamphu.saas.exception.InsufficientStockException;
import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.modal.*;
import com.phamphu.saas.repository.*;
import com.phamphu.saas.service.interfaces.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {

    private final IProductRepository productRepository;
    private final IInventoryRepository inventoryRepository;
    private final ICustomerRepository customerRepository;
    private final IOrderRepository orderRepository;
    private final IPaymentService paymentService;
    private final IStorePaymentConfigService paymentSettingService;
    private final IOrderPaymentService orderPaymentService;
    private final IOrderItemService orderItemService;
    private final IIventoryRepository iventoryRepository;

    /**
     *
     * @param request
     * @param customUserDetails
     * @return
     */

    private PreparedOrder prepareOrderForCheckout(CreateOrderRequest request, CustomUserDetails customUserDetails) {
        User cashier = customUserDetails.getUser();
        if (cashier.getStore() == null) {
            throw new InValidException("Tài khoản chưa thuộc cửa hàng nào");
        }
        if (cashier.getBranch() == null) {
            throw new InValidException("Tài khoản chưa được gán chi nhánh nên không thể tạo đơn hàng");
        }
        Long storeId = cashier.getStore().getId();
        Long branchId = cashier.getBranch().getId();
        int pointsUsed = request.getPointsUsed() == null ? 0 : request.getPointsUsed();

        Customer customer = null;
        if (request.getCustomerId() == null && pointsUsed > 0) {
            throw new InValidException("Khách lẻ không thể sử dụng điểm");
        }
        if(request.getCustomerId() != null){
            Optional<Customer> optionalCustomer = customerRepository.findByIdAndStoreId(request.getCustomerId(), storeId);
            if(optionalCustomer.isEmpty()){
                throw new ResourceNotFound("Không tồn tại khách hàng tại store này");
            }

            if(optionalCustomer.get().getPoints() < pointsUsed){
                throw new InValidException("Số điểm vượt quá số điểm khách hàng đang có");
            }
            customer = optionalCustomer.get();

        }



        double subtotalAmount = 0;
        BigDecimal totalAmount;
        List<PreparedOrderItem> preparedOrderItemList = new ArrayList<>();
        for(CreateOrderItemRequest orderRequest: request.getItems()){
            Optional<Product> optionalProduct = productRepository.findById(orderRequest.getProductId());
            if(optionalProduct.isEmpty()) {
                throw new ResourceNotFound("Sản phẩm không tồn tại");
            }
            Product product = optionalProduct.get();
            if(product.getStore() == null || !product.getStore().getId().equals(storeId)){
                throw new InValidException("Sản phẩm không thuộc cửa hàng này");
            }
            Optional<Inventory> optionalInventory =  inventoryRepository.findByProductIdAndBranchId(product.getId(), branchId);
            if(optionalInventory.isEmpty()){
                throw new InValidException("Sản phẩm " + product.getName() + " chưa có tồn kho ở chi nhánh này");
            }

            preparedOrderItemList.add(PreparedOrderItem.builder().product(product).quantity(orderRequest.getQuantity()).build());
            subtotalAmount += product.getSellingPrice() * orderRequest.getQuantity();
        }
        totalAmount = BigDecimal.valueOf(subtotalAmount - (pointsUsed * PointConstants.POINT_TO_MONEY_RATE));
        return PreparedOrder.builder()
                .customer(customer)
                .subtotalAmount(subtotalAmount)
                .pointsUsed(pointsUsed)
                .discountAmount(pointsUsed * PointConstants.POINT_TO_MONEY_RATE)
                .totalAmount(totalAmount)
                .items(preparedOrderItemList)
                .build();

    }

    private  String generateInvoiceNumber() {
        return "INV" + UUID.randomUUID().toString();
    }

    @Override
    @Transactional
    public CheckoutResponse createOrder(CustomUserDetails customUserDetails, CreateOrderRequest orderRequest) {
        PreparedOrder preparedOrder = prepareOrderForCheckout(orderRequest, customUserDetails);

        return switch (orderRequest.getPaymentType()) {

            case QR -> checkoutQr(preparedOrder, customUserDetails);
            default -> throw new InValidException(
                    "Phương thức thanh toán không được hỗ trợ"
            );
        };






    }

    private Order addOrder(PreparedOrder preparedOrder, CustomUserDetails customUserDetails, PaymentType paymentType) {
        Order saveOrder = Order.builder()
                .totalAmount(preparedOrder.getTotalAmount())
                .subtotalAmount(preparedOrder.getSubtotalAmount())
                .customer(preparedOrder.getCustomer())
                .branch(customUserDetails.getUser().getBranch())
                .store(customUserDetails.getUser().getStore())
                .orderStatus(paymentType == PaymentType.CASH  ? OrderStatus.COMPLETED : OrderStatus.PENDING_PAYMENT)
                .pointsUsed(preparedOrder.getPointsUsed())
                .discountAmount(preparedOrder.getPointsUsed() * PointConstants.POINT_TO_MONEY_RATE)
                .cashier(customUserDetails.getUser())
                .invoiceNumber(generateInvoiceNumber())
                .createdAt(LocalDateTime.now())
                .build();
        return orderRepository.save(saveOrder);


    }



    @Override
    public Order getOrderByInvoiceNumber(String invoiceNumber) {
        Optional<Order> orderOptional = orderRepository.findByInvoiceNumber(invoiceNumber);
        if(orderOptional.isEmpty()){
            throw new ResourceNotFound( "Invoice not found with invoice number: " + invoiceNumber);

        }
        return orderOptional.get();



    }

    @Override
    public void updateOrderStatus(Order order, OrderStatus orderStatus) {
        if(OrderStatus.COMPLETED == orderStatus){
            order.setOrderStatus(OrderStatus.COMPLETED);
        }
        if(OrderStatus.CANCELLED == orderStatus){
            order.setOrderStatus(OrderStatus.CANCELLED);
        }
        orderRepository.save(order);
    }


    private CheckoutResponse checkoutQr(PreparedOrder preparedOrder, CustomUserDetails customUserDetails) {

        Long branchId = customUserDetails.getUser().getBranch().getId();

        // 1. Giữ chỗ trước: hết hàng thì ném exception ngay, chưa tạo đơn, không có QR
        reserveStock(preparedOrder, branchId);


        //Chèn thông tin vào order với thông tin là chưa thanh toán.
        Order order = addOrder(preparedOrder,customUserDetails, PaymentType.QR);

        //Chèn thông tin khách hàng mua những gì vào bảng order_item.
        orderItemService.addOrderItems(order, preparedOrder);

        StorePaymentConfig storePaymentConfig = paymentSettingService.getPaymentSettingByStoreId(customUserDetails.getUser().getStore().getId());
        orderPaymentService.saveOrderPayment(order);
        return paymentService.createQrPayment(order, storePaymentConfig);

    }

//    private CheckoutResponse checkoutCash(PreparedOrder preparedOrder, CustomUserDetails customUserDetails) {
//        addOrder(preparedOrder, customUserDetails, PaymentType.CASH);
//
//
//    }


     private void reserveStock(PreparedOrder preparedOrder, Long branchId) {
        List<PreparedOrderItem> preparedOrderItemList = new ArrayList<>(preparedOrder.getItems());
        List<String> failed = new ArrayList<>();
        for (PreparedOrderItem preparedOrderItem: preparedOrderItemList){
            int updated = iventoryRepository.reserveStock(preparedOrderItem.getProduct().getId(), branchId, preparedOrderItem.getQuantity());
            if (updated == 0) {
                failed.add(preparedOrderItem.getProduct().getName());
            }
        }

        if (!failed.isEmpty()) {
            // ném exception -> transaction rollback, các sản phẩm đã reserve được hoàn lại
            throw new InsufficientStockException("Một số sản phẩm không đủ tồn kho", failed);
        }



    }


}
