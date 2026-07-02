package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.LoginRequest;
import com.phamphu.saas.dto.response.LoginResponse;
import com.phamphu.saas.dto.response.RefreshTokenResponse;

public interface IAuthenticationService {
    LoginResponse loginResponse(LoginRequest loginRequest);
    RefreshTokenResponse refreshTokenResponse(String refreshToken);
    String logout(String refreshToken);

}
