package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.CreateStoreRequest;
import com.phamphu.saas.dto.request.UpdateStoreProfileRequest;
import com.phamphu.saas.dto.response.PageResponse;
import com.phamphu.saas.dto.response.StoreDTO;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.enums.StoreType;
import com.phamphu.saas.modal.Store;
import com.phamphu.saas.service.impl.CustomUserDetails;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface IStoreService {

    StoreDTO getMyStore(CustomUserDetails customUserDetails);
    StoreDTO updateStoreProfile(UpdateStoreProfileRequest updateStoreProfileRequest, CustomUserDetails customUserDetails);
    PageResponse<List<StoreDTO>> getStores(Integer pageNo, String keyword, StoreStatus storeStatus, StoreType storeType);
    Store findStoreById(Long id);
    StoreDTO getStoreProfile(Long id);
    PageResponse<List<StoreDTO>> getPendingStores(String keyword, Integer pageNo);
    Store createStore(CreateStoreRequest storeRequest);
    StoreDTO updateStoreStatusById(Long storeId);
}
