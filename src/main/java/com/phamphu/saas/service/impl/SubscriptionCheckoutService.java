package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.request.SubscriptionRequest;
import com.phamphu.saas.dto.response.SubscriptionCheckoutResponse;
import com.phamphu.saas.enums.SubscriptionStatus;
import com.phamphu.saas.modal.Subscription;
import com.phamphu.saas.modal.SubscriptionPlan;
import com.phamphu.saas.service.interfaces.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class SubscriptionCheckoutService implements ISubscriptionCheckoutService {
    private final ISubscriptionService subscriptionService;
    private final ISubscriptionPaymentService subscriptionPaymentService;
    private final ISubscriptionCheckoutPaymentService subscriptionCheckoutPaymentService;
    private final ISubscriptionPlanService subscriptionPlanService;


    private SubscriptionCheckoutResponse initiateSubscriptionCheckout(SubscriptionPlan subscriptionPlan, CustomUserDetails customUserDetails) {

        Subscription subscription = subscriptionService.createPendingSubscription(subscriptionPlan, customUserDetails);
        subscriptionPaymentService.createPendingSubscriptionPayment(subscription);
        return subscriptionCheckoutPaymentService.createQrPayment(subscription);




    }


    @Override
    public SubscriptionCheckoutResponse subscriptionRegistration(SubscriptionRequest subscriptionRequest, CustomUserDetails customUserDetails) {
        Long storeId  = customUserDetails.getUser().getStore().getId();
        subscriptionService.validateNoActiveSubscription(storeId);
        SubscriptionPlan subscriptionPlan = subscriptionPlanService.getSubscriptionPlanById(subscriptionRequest.getSubscriptionPlanId());
        return initiateSubscriptionCheckout(subscriptionPlan, customUserDetails);



    }

    @Override
    public SubscriptionCheckoutResponse subscriptionRenewal(CustomUserDetails customUserDetails) {

    }

    private int getDaysInMonth(LocalDate date) {
        return date.lengthOfMonth();
    }

    @Override
    public SubscriptionCheckoutResponse subscriptionUpgrade(SubscriptionRequest subscriptionRequest, CustomUserDetails customUserDetails) {
        SubscriptionPlan subscriptionPlan = subscriptionPlanService.getSubscriptionPlanById(subscriptionRequest.getSubscriptionPlanId());
        Long storeId = customUserDetails.getUser().getStore().getId();
        Subscription subscription = subscriptionService.getSubscriptionByStoreIdAndSubscriptionStatus(storeId, SubscriptionStatus.ACTIVE);


        //Dùng ChronoUnit.DAYS.between(startDate, today): //=> Số ngày đã dùng: Ngày hiện tại - ngày bắt đầu.

        //Lấy giá của gói - (Lấy giá của gói subscription hiện tại / số ngày của tháng đó * số ngày đã dùng) = Tiền thừa còn lại.
        long usedDay = ChronoUnit.DAYS.between(subscription.getStartDate(), LocalDate.now());
        BigDecimal remainMoney = subscription.getSubscriptionPlan().getPrice()
                .subtract(
                        subscription.getSubscriptionPlan().getPrice()
                                .divide(
                                        BigDecimal.valueOf(getDaysInMonth(subscription.getStartDate())),
                                        10,
                                        RoundingMode.HALF_UP
                                )
                                .multiply(BigDecimal.valueOf(usedDay))
                );

        LocalDate today = LocalDate.now();

        int totalDays = today.lengthOfMonth();
        int remainingDays = totalDays - today.getDayOfMonth() + 1;

        BigDecimal upgradeAmount = subscriptionPlan.getPrice()
                .multiply(BigDecimal.valueOf(remainingDays))
                .divide(
                        BigDecimal.valueOf(totalDays),
                        2,
                        RoundingMode.HALF_UP
                )
                .subtract(remainMoney);



        //Giá bây giờ phải trả để nâng cấp: Giá của gói nâng cấp / tháng hiện tại  * (còn bao nhiêu ngày của tháng) - Tiền thừa còn lại = Số tiền phải trả = Hiện QR.
        //Đổi ACTIVE thành Upgrades khi thanh toán thành công
        //Chèn thêm một 1 subscription ở ngày hiện tại luôn với trạng thái PENDING chưa thanh toán
    }

    @Override
    public SubscriptionCheckoutResponse subscriptionDowngrade(SubscriptionRequest subscriptionRequest, CustomUserDetails customUserDetails) {
        return null;
    }
}
