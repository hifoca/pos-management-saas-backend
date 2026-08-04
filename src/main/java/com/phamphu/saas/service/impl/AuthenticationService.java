package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.request.LoginRequest;
import com.phamphu.saas.dto.response.*;
import com.phamphu.saas.enums.TokenType;
import com.phamphu.saas.exception.InValidException;
import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.mapper.UserMapper;
import com.phamphu.saas.modal.Token;
import com.phamphu.saas.modal.User;
import com.phamphu.saas.repository.ITokenRepository;
import com.phamphu.saas.repository.IUserRepository;
import com.phamphu.saas.service.interfaces.IAuthenticationService;
import com.phamphu.saas.service.interfaces.ITokenService;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationService implements IAuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final IUserRepository userRepository;
    private final ITokenService tokenService;
    private final UserDetailsService userDetailsService;
    private final ITokenRepository tokenRepository;

    @Value("${jwt.access-token-expiration}")
    private Long accessTokenExpiration;

    @Value("${jwt.refresh-token-expiration}")
    private Long refreshTokenExpiration;


    @Override
    public LoginResponse loginResponse(LoginRequest loginRequest, HttpServletResponse response) {
        Authentication authentication =  authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        CustomUserDetails userDetails =  (CustomUserDetails)authentication.getPrincipal();
        String accessToken = jwtService.generationAccessToken(userDetails, TokenType.ACCESS_TOKEN);
        String refreshToken = jwtService.generationRefreshToken(userDetails, TokenType.REFRESH_TOKEN);

        //set lastLogin
        User user = userDetails.getUser();
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);



        //get roles of user
        Set<String> roleSet = jwtService.getRoles(userDetails);

        //save token
        Token token = Token.builder()
                .email(userDetails.getUsername())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

        tokenService.saveToken(token);


        setTokensCookie(response, accessToken, refreshToken);


        return LoginResponse.builder()
                .user(UserMapper.toDTO(user))
                .storeId(user.getStore().getId())
                .branchId(user.getBranch().getId())
                .build();

    }

    @Override
    public RefreshTokenResponse refreshTokenResponse(String refreshToken, HttpServletResponse response) {
        if(StringUtils.isBlank(refreshToken)){
            throw new InValidException("Missing refresh token");
        }
        String username = jwtService.extractUserName(refreshToken, TokenType.REFRESH_TOKEN);
        CustomUserDetails userDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(username);

        if(!jwtService.isValidToken(userDetails, refreshToken, TokenType.REFRESH_TOKEN)){
            throw new InValidException("Invalid refresh token");

        }

        String newAccessToken = jwtService.generationAccessToken(userDetails, TokenType.ACCESS_TOKEN);
        setAccessTokenCookie(response, newAccessToken);


        User user = userDetails.getUser();
        return RefreshTokenResponse.builder()
                .user(UserMapper.toDTO(user))
                .build();



    }

    @Override
    public void logout(String refreshToken, HttpServletResponse response) {
        if(StringUtils.isBlank(refreshToken)){
            log.error("[AUTH] Refresh token not found in cookies");
            throw new InValidException("Missing refresh token");
        }

        String username = jwtService.extractUserName(refreshToken, TokenType.REFRESH_TOKEN);

        Optional<Token> optionalToken = tokenRepository.findByEmail(username);
        if(optionalToken.isPresent()){
            tokenRepository.delete(optionalToken.get());

        }else{
            throw new ResourceNotFound("Token not found");
        }
        clearTokensCookie(response);
    }

    // ═══════════════════════════════════════════════════════════
    // HELPER METHODS - Cookie Management
    // ═══════════════════════════════════════════════════════════


    private void setTokensCookie(HttpServletResponse response, String accessToken, String refreshToken){
        setAccessTokenCookie(response, accessToken);
        setRefreshTokenCookie(response, refreshToken);

    }

    private void setAccessTokenCookie(HttpServletResponse response, String accessToken){
        ResponseCookie cookie = ResponseCookie
                .from("accessToken", accessToken)
                .httpOnly(true)
                .path("/")
                .maxAge(Duration.ofMillis(accessTokenExpiration))
                .sameSite("Strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());





    }

    private void setRefreshTokenCookie(HttpServletResponse response, String refreshToken){
        ResponseCookie cookie = ResponseCookie
                .from("refreshToken", refreshToken)
                .httpOnly(true)
                .path("/")
                .maxAge( Duration.ofMillis(refreshTokenExpiration))
                .sameSite("Strict")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());


    }


    private void clearTokensCookie(HttpServletResponse response) {
        clearAccessTokenCookie(response);
        clearRefreshTokenCookie(response);
    }


    private void clearAccessTokenCookie(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie
                .from("accessToken", "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

    }


    private void clearRefreshTokenCookie(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie
                .from("refreshToken", "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

    }


}
