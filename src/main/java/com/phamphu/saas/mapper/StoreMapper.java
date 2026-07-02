package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.StoreDTO;
import com.phamphu.saas.modal.Store;

public class StoreMapper {




    public static StoreDTO toDTO(Store store){
        return StoreDTO.builder()
                .id(store.getId())
                .brand(store.getBrand())
                .description(store.getDescription())
                .description(store.getDescription())
                .build();

    }
}
