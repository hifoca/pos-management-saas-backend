package com.phamphu.saas.controller.subscriptionplan;

import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.dto.response.SubscriptionPlanDTO;
import com.phamphu.saas.service.interfaces.ISubscriptionPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/subscription")
@RequiredArgsConstructor
@Tag(name = "Subscription", description = "APIs gói đăng ký")
public class SubscriptionPlanController {

    private final ISubscriptionPlanService subscriptionPlanServiceService;

    @GetMapping("")
    @Operation(summary = "Lấy danh sách các gói đăng ký")
    public ResponseData<List<SubscriptionPlanDTO>> getSubscriptionPlans() {
        return new ResponseData<>("Get subscription plans success", subscriptionPlanServiceService.getSubscriptionPlans(), HttpStatus.OK.value());
    }



}
