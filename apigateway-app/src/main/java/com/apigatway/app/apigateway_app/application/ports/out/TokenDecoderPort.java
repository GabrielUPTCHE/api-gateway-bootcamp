package com.apigatway.app.apigateway_app.application.ports.out;

import com.apigatway.app.apigateway_app.domain.model.Token;

public interface TokenDecoderPort {
    public boolean isValid(String token);
    public Token extractTokenData(String token);
}
