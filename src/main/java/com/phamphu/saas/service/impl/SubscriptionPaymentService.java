package com.phamphu.saas.service.impl;

import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.PaymentType;
import com.phamphu.saas.modal.Subscription;
import com.phamphu.saas.modal.SubscriptionPayment;
import com.phamphu.saas.repository.ISubscriptionPaymentRepository;
import com.phamphu.saas.service.interfaces.ISubscriptionPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubscriptionPaymentService implements ISubscriptionPaymentService {

    private final ISubscriptionPaymentRepository subscriptionPaymentRepository;

    @Override
    public void createPendingSubscriptionPayment(Subscription subscription) {

        SubscriptionPayment subscriptionPayment = SubscriptionPayment.builder()
                .paymentStatus(PaymentStatus.PENDING)
                .paymentType(PaymentType.QR)
                .store(subscription.getStore())
                .subscription(subscription)
                .build();

        subscriptionPaymentRepository.save(subscriptionPayment);

    }
}
