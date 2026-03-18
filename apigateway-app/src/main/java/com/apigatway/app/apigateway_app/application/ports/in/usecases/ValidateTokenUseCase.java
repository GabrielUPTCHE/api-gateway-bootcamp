package com.apigatway.app.apigateway_app.application.ports.in.usecases;

import com.apigatway.app.apigateway_app.domain.model.Token;

public interface ValidateTokenUseCase {
    public boolean isTokenValid(String token);
    public Token getToken(String token);
}
