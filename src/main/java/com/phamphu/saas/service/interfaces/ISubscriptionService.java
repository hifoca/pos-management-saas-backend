package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.SubscriptionRequest;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.enums.SubscriptionStatus;
import com.phamphu.saas.modal.Subscription;
import com.phamphu.saas.modal.SubscriptionPlan;
import com.phamphu.saas.service.impl.CustomUserDetails;
import jdk.jshell.Snippet;

public interface ISubscriptionService {

    Subscription createPendingSubscription(SubscriptionPlan subscriptionPlan, CustomUserDetails customUserDetails);
    void validateNoActiveSubscription(Long storeId);
    Subscription getSubscriptionByStoreIdAndSubscriptionStatus(Long storeId, SubscriptionStatus subscriptionStatus);


}
