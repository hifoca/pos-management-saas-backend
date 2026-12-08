package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.enums.PointTransactionType;
import com.phamphu.saas.modal.Customer;
import com.phamphu.saas.modal.Order;

public interface ICustomerPointTransactionService {
    void processOrderPoints(Customer customer, Integer point, Order order, PointTransactionType pointTransactionType);
}
