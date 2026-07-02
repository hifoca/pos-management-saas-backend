package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class RefreshTokenResponse {
    private String accessToken;
    private String refreshToken;
}
