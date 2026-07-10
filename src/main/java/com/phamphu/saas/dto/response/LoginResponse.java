package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class LoginResponse {
    private String accessToken;
    private String refreshToken;
    private UserDTO user;
    private Long storeId;
    private Long branchId;
}
