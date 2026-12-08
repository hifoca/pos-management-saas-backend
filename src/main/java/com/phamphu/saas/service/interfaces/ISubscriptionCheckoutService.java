package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.SubscriptionRequest;
import com.phamphu.saas.dto.response.SubscriptionCheckoutResponse;
import com.phamphu.saas.service.impl.CustomUserDetails;

public interface ISubscriptionCheckoutService {

    SubscriptionCheckoutResponse subscriptionRegistration(SubscriptionRequest subscriptionRequest, CustomUserDetails customUserDetails);

    SubscriptionCheckoutResponse subscriptionRenewal( CustomUserDetails customUserDetails);
    SubscriptionCheckoutResponse subscriptionUpgrade(SubscriptionRequest subscriptionRequest, CustomUserDetails customUserDetails);
    SubscriptionCheckoutResponse subscriptionDowngrade(SubscriptionRequest subscriptionRequest, CustomUserDetails customUserDetails);

}
