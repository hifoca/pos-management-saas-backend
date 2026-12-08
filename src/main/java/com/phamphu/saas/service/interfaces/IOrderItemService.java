package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.internal.PreparedOrder;
import com.phamphu.saas.dto.response.OrderItemDTO;
import com.phamphu.saas.dto.response.PaymentResultResponse;
import com.phamphu.saas.modal.Order;

import java.util.List;

public interface IOrderItemService {

    void addOrderItems(Order order, PreparedOrder preparedOrder);
    PaymentResultResponse getInvoiceDetails(Order order);

}
