package com.phamphu.saas.repository;

import com.phamphu.saas.modal.SubscriptionPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISubscriptionPaymentRepository extends JpaRepository<SubscriptionPayment, Long> {
}
