package com.phamphu.saas.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class SubscriptionRequest {



    @NotNull(message = "Subscription Plan ID không được để trống")
    private Long subscriptionPlanId;

}
