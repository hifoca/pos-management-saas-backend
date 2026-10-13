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
import com.phamphu.saas.repository.ICustomerRepository;
import com.phamphu.saas.repository.IInventoryRepository;
import com.phamphu.saas.repository.IOrderRepository;
import com.phamphu.saas.repository.IProductRepository;
import com.phamphu.saas.service.interfaces.IOrderService;
import com.phamphu.saas.service.interfaces.IOrderPaymentService;
import com.phamphu.saas.service.interfaces.IStorePaymentConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.time.LocalDateTime;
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
    private final IOrderPaymentService orderPaymentService;
    private final IStorePaymentConfigService paymentSettingService;


    private PreparedOrder prepareOrderForCheckout(CreateOrderRequest request, CustomUserDetails customUserDetails) {
        Long storeId = customUserDetails.getUser().getStore().getId();
        Long branchId = customUserDetails.getUser().getBranch().getId();

        Customer customer = null;
        if (request.getCustomerId() == null && request.getPointsUsed() > 0) {
            throw new InValidException("Khách lẻ không thể sử dụng điểm");
        }
        if(request.getCustomerId() != null){
            Optional<Customer> optionalCustomer = customerRepository.findByIdAndStoreId(request.getCustomerId(), storeId);
            if(optionalCustomer.isEmpty()){
                throw new RuntimeException("Không tồn tại khách hàng tại store này");
            }

            if(optionalCustomer.get().getPoints() < request.getPointsUsed()){
                throw new RuntimeException("Số điểm vượt quá số điểm khách hàng đang có");
            }
            customer = optionalCustomer.get();

        }



        double subtotalAmount = 0;
        BigDecimal totalAmount;
        List<PreparedOrderItem> preparedOrderItemList = null;
        for(CreateOrderItemRequest orderRequest: request.getItems()){
            Optional<Product> optionalProduct = productRepository.findById(orderRequest.getProductId());
            if(optionalProduct.isEmpty()) {
                throw new ResourceNotFound("Sản phẩm không tồn tại");
            }
            Product product = optionalProduct.get();
            if(!product.getStore().getId().equals(storeId)){
                throw new InValidException("Sản phẩm không thuộc cửa hàng này");
            }
            Optional<Inventory> optionalInventory =  inventoryRepository.findByProductIdAndBranchId(product.getId(), branchId);
            if(optionalInventory.isEmpty()){
                throw new RuntimeException("Sản phẩm chưa tồn kho ở chi nhánh này");
            }
            if(optionalInventory.get().getQuantity() < orderRequest.getQuantity()){
                throw new InsufficientStockException( "Sản phẩm " + product.getName()
                        + " không đủ số lượng " );
            }
            preparedOrderItemList.add(PreparedOrderItem.builder().product(product).quantity(orderRequest.getQuantity()).build());
            subtotalAmount += product.getSellingPrice() * orderRequest.getQuantity();
        }
        totalAmount = BigDecimal.valueOf(subtotalAmount - (request.getPointsUsed() * PointConstants.POINT_TO_MONEY_RATE));
        return PreparedOrder.builder()
                .customer(customer)
                .subtotalAmount(subtotalAmount)
                .pointsUsed(request.getPointsUsed())
                .discountAmount(request.getPointsUsed() * PointConstants.POINT_TO_MONEY_RATE)
                .totalAmount(totalAmount)
                .items(preparedOrderItemList)
                .build();

    }

    private String generateInvoiceNumber() {
        return "INV-" + UUID.randomUUID().toString();
    }



    private Order addOrder(PreparedOrder preparedOrder, CustomUserDetails customUserDetails, PaymentType paymentType) {
        Order saveOrder = Order.builder()
                .totalAmount(preparedOrder.getTotalAmount())
                .subtotalAmount(preparedOrder.getSubtotalAmount())
                .customer(preparedOrder.getCustomer())
                .branch(customUserDetails.getUser().getBranch())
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
    public CheckoutResponse createOrder(CustomUserDetails customUserDetails, CreateOrderRequest orderRequest) {
        PreparedOrder preparedOrder = prepareOrderForCheckout(orderRequest, customUserDetails);

        return switch (orderRequest.getPaymentType()) {

            case QR -> checkoutQr(preparedOrder, customUserDetails);
            default -> throw new IllegalArgumentException(
                    "Phương thức thanh toán không được hỗ trợ"
            );
        };






    }

    private CheckoutResponse checkoutQr(PreparedOrder preparedOrder, CustomUserDetails customUserDetails) {
        Order order =  addOrder(preparedOrder,customUserDetails, PaymentType.QR);
        StorePaymentConfig storePaymentConfig = paymentSettingService.getPaymentSettingByStoreId(customUserDetails.getUser().getStore().getId());
        return orderPaymentService.createQrPayment(order, storePaymentConfig);

    }

//    private CheckoutResponse checkoutCash(PreparedOrder preparedOrder, CustomUserDetails customUserDetails) {
//        addOrder(preparedOrder, customUserDetails, PaymentType.CASH);
//
//
//    }


}
