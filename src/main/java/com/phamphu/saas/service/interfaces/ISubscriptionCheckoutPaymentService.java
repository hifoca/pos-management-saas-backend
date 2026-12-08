package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.response.SubscriptionCheckoutResponse;
import com.phamphu.saas.modal.Subscription;


public interface ISubscriptionCheckoutPaymentService {
    SubscriptionCheckoutResponse createQrPayment(
            Subscription subscription
    );

}
