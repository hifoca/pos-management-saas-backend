package com.phamphu.saas.controller.subscription;

import com.phamphu.saas.dto.request.SubscriptionRequest;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.dto.response.SubscriptionCheckoutResponse;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.ISubscriptionCheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final ISubscriptionCheckoutService subscriptionCheckoutService;

    @PostMapping("/register")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseData<SubscriptionCheckoutResponse> subscriptionRegistration(
            @RequestBody SubscriptionRequest subscriptionRequest, @AuthenticationPrincipal CustomUserDetails customUserDetails) {

        SubscriptionCheckoutResponse response =
                subscriptionCheckoutService.b(subscriptionRequest, customUserDetails);

        return new ResponseData<>(
                "Tạo thanh toán Subscription thành công",
                response,
                HttpStatus.OK.value());


    }











}
