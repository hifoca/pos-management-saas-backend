package com.phamphu.saas.controller.payment;

import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.service.interfaces.IIventoryService;
import com.phamphu.saas.service.interfaces.IOrderItemService;
import com.phamphu.saas.service.interfaces.IOrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PaymentResultController {
    private final IOrderService orderService;
    private final IOrderItemService orderItemService;
    private final IIventoryService iventoryService;

    @GetMapping("/payment/status/success")
    public ResponseData<?> getPaymentSuccessStatus(@RequestParam(name = "invoice") String invoice){
        //Có exception bắn ra ở đoạn này.
        Order order = orderService.getOrderByInvoiceNumber(invoice);

        if(order.getOrderStatus() == OrderStatus.COMPLETED){
            return new ResponseData<>("Thanh toán thành công", orderItemService.getInvoiceDetails(order), HttpStatus.OK.value());

        }
        if(order.getOrderStatus() == OrderStatus.CANCELLED){
            return new ResponseData<>("Đơn hàng " + order.getInvoiceNumber() + " đã được hủy", HttpStatus.OK.value());
        }

        return new ResponseData<>("Đang xác nhận thanh toán", HttpStatus.ACCEPTED.value());

    }

    @GetMapping("/payment/status/cancel")
    @Transactional
    public ResponseData<?> cancelPendingPayment(@RequestParam(name = "invoice") String invoice){
        Order order = orderService.getOrderByInvoiceNumber(invoice);

        if(order.getOrderStatus() == OrderStatus.PENDING_PAYMENT){

            //Giữ quantity, trừ rever quantity
            iventoryService.releaseStock(order.getBranch().getId(), order.getId());
            //Cập nhật cancel
            orderService.updateOrderStatus(order, OrderStatus.CANCELLED);

            return new ResponseData<>("Đơn hàng "+ order.getInvoiceNumber() + " đã được hủy thành công", HttpStatus.OK.value());

        }
        if(order.getOrderStatus() == OrderStatus.CANCELLED){
            return new ResponseData<>("Đơn hàng "+order.getInvoiceNumber() +" đã được hủy trước đó", HttpStatus.OK.value());
        }
        return new ResponseData<>("Đơn hàng đã được thanh toán nên không thể hủy", HttpStatus.CONFLICT.value());


    }






}
