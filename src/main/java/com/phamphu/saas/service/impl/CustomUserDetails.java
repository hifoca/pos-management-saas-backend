package com.phamphu.saas.service.impl;

import com.phamphu.saas.modal.User;
import com.phamphu.saas.modal.UserRole;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
@Getter
public class CustomUserDetails implements UserDetails {
    private User user;

    public CustomUserDetails(User user){
        this.user = user;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authoritySet = new HashSet<>();
        Set<UserRole> userRoles = user.getUserRoles();
        for (UserRole userRole : userRoles) {
            authoritySet.add(new SimpleGrantedAuthority("ROLE_" + userRole.getRole().getName()));
        }

        return authoritySet;
    }

    @Override
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getEmail();
    }
}
