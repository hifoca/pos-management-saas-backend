package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.IpnRequest;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.OrderPayment;

public interface IOrderPaymentService {

    void saveOrderPayment(Order order);
    OrderPayment getOrderPaymentByOrder(Order order);
    void savePaymentGatewayResponse(IpnRequest ipnRequest, Order order);
}
