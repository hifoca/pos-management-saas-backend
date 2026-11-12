package com.phamphu.saas.repository;


import com.phamphu.saas.modal.Order;
import com.phamphu.saas.modal.OrderPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IOrderPaymentRepository extends JpaRepository<OrderPayment, Long> {

    boolean existsByTransactionId(Long transactionId);

    Optional<OrderPayment> findByOrder(Order order);
}
