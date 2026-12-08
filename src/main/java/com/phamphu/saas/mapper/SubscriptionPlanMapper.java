package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.SubscriptionPlanDTO;
import com.phamphu.saas.modal.SubscriptionPlan;

public class SubscriptionPlanMapper {

    public static SubscriptionPlanDTO toDTO(SubscriptionPlan subscriptionPlan){
        return SubscriptionPlanDTO.builder()
                .price(subscriptionPlan.getPrice())
                .maxBranches(subscriptionPlan.getMaxBranches())
                .description(subscriptionPlan.getDescription())
                .maxUsers(subscriptionPlan.getMaxUsers())
                .enableInventory(subscriptionPlan.getEnableInventory())
                .enableAdvancedReports(subscriptionPlan.getEnableAdvancedReports())
                .maxProducts(subscriptionPlan.getMaxProducts())
                .id(subscriptionPlan.getId())
                .enableIntegrations(subscriptionPlan.getEnableIntegrations())
                .enableInvoiceBranding(subscriptionPlan.getEnableInvoiceBranding())
                .name(subscriptionPlan.getName())
                .enableEcommerce(subscriptionPlan.getEnableEcommerce())
                .build();

    }
}
