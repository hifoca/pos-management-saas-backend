package com.phamphu.saas.controller.authentication;

import com.phamphu.saas.dto.request.LoginRequest;
import com.phamphu.saas.dto.request.TenantRegistrationRequest;
import com.phamphu.saas.dto.response.LoginResponse;
import com.phamphu.saas.dto.response.RefreshTokenResponse;
import com.phamphu.saas.dto.response.ResponseData;

import com.phamphu.saas.dto.response.UserDTO;
import com.phamphu.saas.service.interfaces.IAuthenticationService;
import com.phamphu.saas.service.interfaces.ITenantRegistrationService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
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
    private final ITenantRegistrationService tenantRegistrationService;

    @PostMapping("/login")
    public ResponseData<LoginResponse> login(@RequestBody LoginRequest loginRequest, HttpServletResponse response){
        log.info("[AUTH] Processing login request for username: {}", loginRequest.getEmail());
        LoginResponse loginResponse = authenticationService.loginResponse(loginRequest, response);
        log.info("[AUTH] Login successful for username: {}", loginRequest.getEmail());
        return new ResponseData<>("Login success", loginResponse, HttpStatus.OK.value());

    }


    @PostMapping("/refresh")
    public ResponseData<RefreshTokenResponse> refreshToken(@CookieValue(name = "refreshToken", required = false) String refreshToken, HttpServletResponse  response){
        log.info("[AUTH] Processing refresh token request");
        RefreshTokenResponse refreshTokenResponse = authenticationService.refreshTokenResponse(refreshToken, response);
        log.info("[AUTH] Refresh token completed successfully");
        return new ResponseData<>("Refresh token success", refreshTokenResponse, HttpStatus.OK.value());


    }

    @PostMapping("/logout")
    public ResponseData<String> logout(@CookieValue(name = "refreshToken", required = false) String refreshToken,
                                       HttpServletResponse response) {
        log.info("[AUTH] Processing logout request");
        authenticationService.logout(refreshToken, response);
        log.info("[AUTH] Logout completed successfully");
        return new ResponseData<>("Logout success", "Logged out successfully", HttpStatus.OK.value());
    }

    //API để gửi lên thông tin của cửa hàng để đăng ký.
    @PostMapping("/register")
    public ResponseData<UserDTO> register(@RequestBody @Valid TenantRegistrationRequest registrationRequest){
       UserDTO userDTO =  tenantRegistrationService.registerTenant(registrationRequest);
        return new ResponseData<>(
                "Registration successful. Please verify your email.",
                userDTO,
                HttpStatus.CREATED.value()
        );

    }



}
