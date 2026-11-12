package com.phamphu.saas.service.interfaces;

public interface IIventoryService {

    void confirmStock(Long branchId, Long orderId);
    void releaseStock(Long branchId, Long orderId);
}
