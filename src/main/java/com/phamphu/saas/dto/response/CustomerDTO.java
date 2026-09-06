package com.phamphu.saas.dto.response;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomerDTO {


    private Long id;


    private String fullName;


    private String phone;


    private String email;


    private int points;
}
