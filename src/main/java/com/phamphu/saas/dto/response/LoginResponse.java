package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class LoginResponse {
    private UserDTO user;
}
