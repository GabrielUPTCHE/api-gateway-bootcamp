package com.apigatway.app.apigateway_app.application.service;

import com.apigatway.app.apigateway_app.application.ports.in.usecases.ValidateTokenUseCase;
import com.apigatway.app.apigateway_app.application.ports.out.TokenDecoderPort;
import com.apigatway.app.apigateway_app.domain.model.Token;

public class ValidateTokenService implements ValidateTokenUseCase {

    private final TokenDecoderPort tokenDecoderPort;

    public ValidateTokenService(TokenDecoderPort tokenDecoderPort){
        this.tokenDecoderPort = tokenDecoderPort;
    }

    @Override
    public boolean isTokenValid(String token) {
        return this.tokenDecoderPort.isValid(token);
    }

    @Override
    public Token getToken(String token) {
       return this.tokenDecoderPort.extractTokenData(token);
    }

}
