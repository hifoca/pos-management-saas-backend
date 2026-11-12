package com.phamphu.saas.service.interfaces;
import com.phamphu.saas.dto.request.CreateOrderRequest;

import com.phamphu.saas.dto.response.CheckoutResponse;
import com.phamphu.saas.enums.OrderStatus;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.service.impl.CustomUserDetails;


public interface IOrderService {


    CheckoutResponse createOrder(CustomUserDetails customUserDetails, CreateOrderRequest orderRequest);
    Order getOrderByInvoiceNumber(String invoiceNumber);
    void updateOrderStatus(Order order, OrderStatus orderStatus);
    void
}
