package com.phamphu.saas.service.impl;
import com.phamphu.saas.dto.response.SubscriptionPlanDTO;
import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.mapper.SubscriptionPlanMapper;
import com.phamphu.saas.modal.SubscriptionPlan;
import com.phamphu.saas.repository.ISubscriptionPlanRepository;
import com.phamphu.saas.service.interfaces.ISubscriptionPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class SubscriptionPlanService implements ISubscriptionPlanService {

    private final ISubscriptionPlanRepository subscriptionPlanRepository;

    @Override
    public List<SubscriptionPlanDTO> getSubscriptionPlans() {
        return subscriptionPlanRepository.findAll()
                .stream()
                .map(SubscriptionPlanMapper::toDTO)
                .toList();



    }

    @Override
    public SubscriptionPlan getSubscriptionPlanById(Long id) {
        return subscriptionPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound(
                        "Không tìm thấy gói đăng ký với ID: " + id
                ));
    }
}
