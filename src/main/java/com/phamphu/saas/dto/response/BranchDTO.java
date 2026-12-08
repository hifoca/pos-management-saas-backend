package com.phamphu.saas.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BranchDTO {
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
}
