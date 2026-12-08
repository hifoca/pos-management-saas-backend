package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.request.CreateStoreRequest;
import com.phamphu.saas.dto.response.StoreDTO;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.modal.Store;

public class StoreMapper {




    public static StoreDTO toDTO(Store store){
        return StoreDTO.builder()
                .id(store.getId())
                .brand(store.getBrand())
                .description(store.getDescription())
                .logoUrl(store.getLogoUrl())
                .contactEmail(store.getContactEmail())
                .contactPhone(store.getContactPhone())
                .businessRegistrationNumber(store.getBusinessRegistrationNumber())
                .storeType(store.getStoreType().toString())
                .build();

    }

    public static Store toEntity(CreateStoreRequest storeRequest){
        return Store.builder()
                .contactPhone(storeRequest.getContactPhone())
                .brand(storeRequest.getBranch())
                .contactEmail(storeRequest.getContactEmail())
                .businessRegistrationNumber(storeRequest.getBusinessRegistrationNumber())
                .storeType(storeRequest.getStoreType())
                .status(StoreStatus.PENDING)
                .build();
    }
}
