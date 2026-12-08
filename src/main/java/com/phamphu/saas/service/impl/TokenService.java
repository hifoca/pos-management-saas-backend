package com.phamphu.saas.service.impl;

import com.phamphu.saas.modal.Token;
import com.phamphu.saas.repository.ITokenRepository;
import com.phamphu.saas.service.interfaces.ITokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TokenService implements ITokenService {

    private final ITokenRepository tokenRepository;

    @Override
    public void saveToken(Token token) {
        Optional<Token> optionalToken = tokenRepository.findByEmail(token.getEmail());
        if(optionalToken.isEmpty()){
            tokenRepository.save(token);
        }else{
            Token existingToken = optionalToken.get();
            existingToken.setAccessToken(token.getAccessToken());
            existingToken.setRefreshToken(token.getRefreshToken());
            tokenRepository.save(existingToken);

        }


    }

    @Override
    public void deleteToken(Token token) {
        tokenRepository.delete(token);



    }
}
