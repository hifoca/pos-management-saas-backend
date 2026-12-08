package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.request.SubscriptionRequest;
import com.phamphu.saas.enums.PaymentStatus;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.enums.SubscriptionStatus;
import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.modal.Store;
import com.phamphu.saas.modal.Subscription;
import com.phamphu.saas.modal.SubscriptionPlan;
import com.phamphu.saas.repository.ISubscriptionRepository;
import com.phamphu.saas.service.interfaces.IStoreService;
import com.phamphu.saas.service.interfaces.ISubscriptionPlanService;
import com.phamphu.saas.service.interfaces.ISubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubscriptionService implements ISubscriptionService {

    private final IStoreService storeService;
    private final ISubscriptionPlanService subscriptionPlanService;
    private final ISubscriptionRepository subscriptionRepository;

    private  String generateOrderNumber() {
        return "SUB" + UUID.randomUUID().toString();
    }

    @Override
    public Subscription createPendingSubscription(SubscriptionPlan subscriptionPlan, CustomUserDetails customUserDetails) {
        Store store = storeService.findStoreById(customUserDetails.getUser().getStore().getId());
        Subscription subscription = Subscription.builder()
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusMonths(1))
                .store(store)
                .subscriptionPlan(subscriptionPlan)
                .paymentStatus(PaymentStatus.PENDING)
                .status(SubscriptionStatus.PENDING)
                .orderNumber(generateOrderNumber())
                .build();

        return subscriptionRepository.save(subscription);

    }

    @Override
    public void validateNoActiveSubscription(Long storeId) {
        boolean exist = subscriptionRepository.existsByStoreIdAndStatus(storeId, SubscriptionStatus.ACTIVE);
        if(exist){
            throw new RuntimeException(
                    "Store already has an active subscription"
            );
        }

    }

    @Override
    public Subscription getSubscriptionByStoreIdAndSubscriptionStatus(Long storeId, SubscriptionStatus subscriptionStatus) {
        Optional<Subscription> subscription = subscriptionRepository.findByStoreIdAndStatus(storeId, subscriptionStatus);
        if(subscription.isEmpty()){
            throw new ResourceNotFound( "Subscription not found with storeId: " + storeId
                    + " and status: " + subscriptionStatus.toString());
        }
        return subscription.get();
    }




}
