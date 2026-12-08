package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.BranchDTO;
import com.phamphu.saas.modal.Branch;

public class BranchMapper {




    public static BranchDTO toDTO(Branch branch){
        return BranchDTO.builder()
                .id(branch.getId())
                .name(branch.getName())
                .address(branch.getAddress())
                .phone(branch.getPhone())
                .email(branch.getEmail())
                .build();

    }


}
