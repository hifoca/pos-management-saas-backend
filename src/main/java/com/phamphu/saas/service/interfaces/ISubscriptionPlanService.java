package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.response.SubscriptionPlanDTO;
import com.phamphu.saas.modal.SubscriptionPlan;

import java.util.List;

public interface ISubscriptionPlanService {

    List<SubscriptionPlanDTO> getSubscriptionPlans();
    SubscriptionPlan getSubscriptionPlanById(Long id);

}
