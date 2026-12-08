package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.modal.Token;

public interface ITokenService {

    void saveToken(Token token);
    void deleteToken(Token token);
}
