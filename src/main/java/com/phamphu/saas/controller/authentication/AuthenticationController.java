package com.phamphu.saas.controller.authentication;

import com.phamphu.saas.dto.request.LoginRequest;
import com.phamphu.saas.dto.response.LoginResponse;
import com.phamphu.saas.dto.response.RefreshTokenResponse;
import com.phamphu.saas.dto.response.ResponseData;

import com.phamphu.saas.service.interfaces.IAuthenticationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthenticationController {

    private final IAuthenticationService authenticationService;







    @PostMapping("/login")
    public ResponseData<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        log.info("[AUTH] Processing login request for username: {}", loginRequest.getEmail());
        LoginResponse loginResponse = authenticationService.loginResponse(loginRequest);
        log.info("[AUTH] Login successful for username: {}", loginRequest.getEmail());
        return new ResponseData<>("Login success", loginResponse, HttpStatus.OK.value());

    }


    @PostMapping("/refresh")
    public ResponseData<RefreshTokenResponse> refreshToken(@RequestHeader("x-token") String refreshToken){
        log.info("[AUTH] Processing refresh token request");
        RefreshTokenResponse refreshTokenResponse = authenticationService.refreshTokenResponse(refreshToken);
        log.info("[AUTH] Refresh token completed successfully");
        return new ResponseData<>("Refresh token success", refreshTokenResponse, HttpStatus.OK.value());


    }

    @PostMapping("/logout")
    public ResponseData<String> logout(@RequestHeader("x-token") String refreshToken) {
        log.info("[AUTH] Processing logout request");
        String message = authenticationService.logout(refreshToken);
        log.info("[AUTH] Logout completed successfully");
        return new ResponseData<>("Logout success", message, HttpStatus.OK.value());
    }

}
