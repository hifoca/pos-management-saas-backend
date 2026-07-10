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
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService implements IAuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final IUserRepository userRepository;
    private final ITokenService tokenService;
    private final UserDetailsService userDetailsService;
    private final ITokenRepository tokenRepository;


    @Override
    public LoginResponse loginResponse(LoginRequest loginRequest) {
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



        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(UserMapper.toDTO(user))
                .storeId(user.getStore().getId())
                .branchId(user.getBranch().getId())
                .build();

    }

    @Override
    public RefreshTokenResponse refreshTokenResponse(String refreshToken) {
        if(StringUtils.isBlank(refreshToken)){
            throw new InValidException("Missing refresh token");
        }
        String username = jwtService.extractUserName(refreshToken, TokenType.REFRESH_TOKEN);
        CustomUserDetails userDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(username);

        if(!jwtService.isValidToken(userDetails, refreshToken, TokenType.REFRESH_TOKEN)){
            throw new InValidException("Invalid refresh token");

        }

        String accessToken = jwtService.generationAccessToken(userDetails, TokenType.ACCESS_TOKEN);
        return RefreshTokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();



    }

    @Override
    public String logout(String refreshToken) {
        if(StringUtils.isBlank(refreshToken)){
            throw new InValidException("Missing refresh token");
        }

        String username = jwtService.extractUserName(refreshToken, TokenType.REFRESH_TOKEN);

        Optional<Token> optionalToken = tokenRepository.findByEmail(username);
        if(optionalToken.isPresent()){
            tokenRepository.delete(optionalToken.get());
            return "Delete token success";
        }else{
            throw new ResourceNotFound("Token not found");
        }
    }


}
