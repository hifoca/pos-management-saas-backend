package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.modal.User;

import java.util.stream.Collectors;


public class UserMapper {


    public static UserDTO toDTO(User user){
        return UserDTO.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .store(StoreMapper.toDTO(user.getStore()))
                .branch(BranchMapper.toDTO(user.getBranch()))
                .roleSet(user.getUserRoles().stream().map(role -> role.getRole().getName()).collect(Collectors.toSet()))
                .build();


    }
}
