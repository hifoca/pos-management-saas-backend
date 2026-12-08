package com.phamphu.saas.service.impl;

import com.phamphu.saas.modal.User;
import com.phamphu.saas.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final IUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOptional =  userRepository.findByEmail(username);
        if(userOptional.isPresent()){
            return new CustomUserDetails(userOptional.get());
        }else{
            throw new UsernameNotFoundException("User not found");


        }
    }
}
