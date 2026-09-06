package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.request.LoginRequest;
import com.phamphu.saas.dto.response.LoginResponse;
import com.phamphu.saas.dto.response.RefreshTokenResponse;
import jakarta.servlet.http.HttpServletResponse;

public interface IAuthenticationService {
    LoginResponse loginResponse(LoginRequest loginRequest, HttpServletResponse response);
    RefreshTokenResponse refreshTokenResponse(String refreshToken, HttpServletResponse response);
    void logout(String refreshToken, HttpServletResponse response);

}
