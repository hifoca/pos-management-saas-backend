package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.modal.Subscription;

public interface ISubscriptionPaymentService {

    void createPendingSubscriptionPayment(Subscription subscription);
}
