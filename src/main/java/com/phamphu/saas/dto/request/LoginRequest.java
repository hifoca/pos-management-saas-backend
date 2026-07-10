package com.phamphu.saas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

import lombok.Setter;

@Setter
@Getter
public class LoginRequest {

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password không được để trống")
    private String password;


}
