package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.Set;
@Builder
@Getter
public class UserDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private StoreDTO store;
    private BranchDTO branch;
    private Set<String> roleSet;
}
