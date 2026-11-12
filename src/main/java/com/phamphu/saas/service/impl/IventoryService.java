package com.phamphu.saas.service.impl;

import com.phamphu.saas.repository.IIventoryRepository;
import com.phamphu.saas.service.interfaces.IIventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IventoryService implements IIventoryService {

    private final IIventoryRepository iventoryRepository;

    @Override
    public void confirmStock(Long branchId, Long orderId) {
        iventoryRepository.confirmStock(orderId, branchId);

    }

    @Override
    public void releaseStock(Long branchId, Long orderId) {
        iventoryRepository.releaseStock(orderId, branchId);

    }
}
