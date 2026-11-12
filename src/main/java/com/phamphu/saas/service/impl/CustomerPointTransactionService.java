package com.phamphu.saas.service.impl;

import com.phamphu.saas.enums.PointTransactionType;
import com.phamphu.saas.modal.Customer;
import com.phamphu.saas.modal.CustomerPointTransaction;
import com.phamphu.saas.modal.Order;
import com.phamphu.saas.repository.ICustomerPointTransactionRepository;
import com.phamphu.saas.service.interfaces.ICustomerPointTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerPointTransactionService implements ICustomerPointTransactionService {
    private final ICustomerPointTransactionRepository customerPointTransactionRepository;

    @Override
    public void processOrderPoints(Customer customer, Integer point, Order order, PointTransactionType pointTransactionType) {
        if(pointTransactionType == PointTransactionType.EARN){
            earnPoints(customer, point, order);

        }
        if(pointTransactionType == PointTransactionType.REDEEM){
            redeemPoints(customer, point, order);

        }

    }

    private void earnPoints(Customer customer, Integer point, Order order){
        CustomerPointTransaction customerPointTransaction = CustomerPointTransaction.builder()
                .customer(customer)
                .order(order)
                .pointsChange(point)
                .reason("Tích điểm hóa đơn #"+order.getInvoiceNumber())
                .type(PointTransactionType.EARN)
                .build();
        customerPointTransactionRepository.save(customerPointTransaction);

    }

    private void redeemPoints(Customer customer, Integer point, Order order){
        CustomerPointTransaction customerPointTransaction = CustomerPointTransaction.builder()
                .customer(customer)
                .order(order)
                .pointsChange(-point)
                .reason("Đổi điểm hóa đơn #"+order.getInvoiceNumber())
                .type(PointTransactionType.REDEEM)
                .build();
        customerPointTransactionRepository.save(customerPointTransaction);

    }
}
