package com.phamphu.saas.service.impl;

import com.phamphu.saas.enums.TokenType;
import com.phamphu.saas.modal.Token;
import com.phamphu.saas.repository.ITokenRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Jwts;

import java.security.Key;
import java.util.*;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.access-token-key}")
    private String accessTokenKey;

    @Value("${jwt.access-token-expiration}")
    private Long accessTokenExpiration;

    @Value("${jwt.refresh-token-key}")
    private String refreshTokenKey;

    @Value("${jwt.refresh-token-expiration}")
    private Long refreshTokenExpiration;


    private final ITokenRepository tokenRepository;






    public String generationAccessToken(UserDetails userDetails, TokenType tokenType){
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", getRoles(userDetails));
        return generationToken(claims, userDetails.getUsername(), accessTokenExpiration, TokenType.ACCESS_TOKEN);

    }

    public String generationRefreshToken(UserDetails userDetails, TokenType tokenType){
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", getRoles(userDetails));
        return generationToken(claims, userDetails.getUsername(), refreshTokenExpiration, TokenType.REFRESH_TOKEN);

    }

    public Set<String> getRoles(UserDetails userDetails){
        Set<String> stringRole = new HashSet<>();
        for(GrantedAuthority grantedAuthority : userDetails.getAuthorities()){
            stringRole.add(grantedAuthority.getAuthority());
        }
        return stringRole;


    }

    private String generationToken(Map<String, Object> claims, String username, long time, TokenType tokenType){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + time))
                .signWith(getKey(tokenType), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getKey(TokenType tokenType){
        byte[] keyBytes;
        if(tokenType == TokenType.ACCESS_TOKEN){
            keyBytes = Decoders.BASE64.decode(accessTokenKey);
        }else{
            keyBytes = Decoders.BASE64.decode(refreshTokenKey);
        }
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUserName(String token, TokenType tokenType){
        return extractAllClaim(token, tokenType).getSubject();


    }

    public boolean isValidToken(UserDetails userDetails, String token , TokenType tokenType){
        String username = extractUserName(token, tokenType);
        Optional<Token> optionalToken = tokenRepository.findByEmail(username);
        return userDetails.getUsername().equals(username) && !isTokenExpired(token, tokenType) && optionalToken.isPresent();

    }


    private Claims extractAllClaim(String token, TokenType tokenType){
        return Jwts.parserBuilder()
                .setSigningKey(getKey(tokenType))
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

    //Chưa hết hạn thì là false
    private boolean isTokenExpired(String token, TokenType tokenType){
        return extractAllClaim(token, tokenType).getExpiration().before(new Date());
    }





}
