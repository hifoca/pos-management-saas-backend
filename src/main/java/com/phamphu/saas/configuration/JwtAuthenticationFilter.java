package com.phamphu.saas.configuration;

import com.phamphu.saas.enums.TokenType;
import com.phamphu.saas.service.impl.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        logger.info("----------------JwtAuthenticationFilter------------------");

        String token = extractTokenFromCookie(request);
        if(token != null){

            try{
                String username = jwtService.extractUserName(token, TokenType.ACCESS_TOKEN);
                if(SecurityContextHolder.getContext().getAuthentication() == null){
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    if(jwtService.isValidToken(userDetails, token, TokenType.ACCESS_TOKEN)){
                        Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                        SecurityContextHolder.getContext().setAuthentication(authentication);

                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }


        filterChain.doFilter(request, response);



    }

    private String extractTokenFromCookie(HttpServletRequest request){
       Cookie[] cookies = request.getCookies();
       if(cookies != null){
           for (Cookie cookie: cookies){
               if(cookie.getName().equals("accessToken")){
                   return cookie.getValue();
               }
           }

       }
       return null;


    }
}
