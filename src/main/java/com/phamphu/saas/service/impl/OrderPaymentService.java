package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.request.IpnRequest;
import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.OrderPayment;
import com.phamphu.saas.repository.IOrderPaymentRepository;
import com.phamphu.saas.service.interfaces.IOrderPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderPaymentService implements IOrderPaymentService {
    private final IOrderPaymentRepository orderPaymentRepository;
    @Override
    public void saveOrderPayment(Order order) {
        if(order.getOrderStatus() == OrderStatus.PENDING_PAYMENT){
            saveOrderPaymentByQR(order);

        }
        if(order.getOrderStatus() == OrderStatus.COMPLETED){

        }


    }

    @Override
    public OrderPayment getOrderPaymentByOrder(Order order) {
        Optional<OrderPayment> orderPayment = orderPaymentRepository.findByOrder(order);
        if(orderPayment.isEmpty()){
            throw new ResourceNotFound("Không tồn tại order này");
        }
        return orderPayment.get();

    }

    @Override
    public void savePaymentGatewayResponse(IpnRequest ipnRequest, Order order) {
        OrderPayment orderPayment = getOrderPaymentByOrder(order);
        orderPayment.setPaymentStatus(PaymentStatus.SUCCESS);
        orderPayment.setTransactionId(ipnRequest.getTransaction().getTransactionId());
        orderPayment.setPaidAt(ipnRequest.getTransaction().getTransactionDate());
        orderPayment.setPaymentContent(ipnRequest.getOrder().getOrderDescription());
        orderPayment.setReceivedAmount(ipnRequest.getTransaction().getTransactionAmount());
        orderPaymentRepository.save(orderPayment);






    }


    private void saveOrderPaymentByQR(Order order){
        OrderPayment orderPayment = OrderPayment.builder()
                .paymentStatus(PaymentStatus.PENDING)
                .paymentType(PaymentType.QR)
                .order(order)
                .build();
        orderPaymentRepository.save(orderPayment);


    }




}
