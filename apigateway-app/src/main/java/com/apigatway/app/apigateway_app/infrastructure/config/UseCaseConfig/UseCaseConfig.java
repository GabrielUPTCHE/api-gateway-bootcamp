package com.apigatway.app.apigateway_app.infrastructure.config.UseCaseConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.apigatway.app.apigateway_app.application.ports.in.usecases.ValidateTokenUseCase;
import com.apigatway.app.apigateway_app.application.ports.out.TokenDecoderPort;
import com.apigatway.app.apigateway_app.application.service.ValidateTokenService;

@Configuration
public class UseCaseConfig {

    @Bean
    public ValidateTokenUseCase validateTokenUseCase(TokenDecoderPort tokenDecoderPort) {
        return new ValidateTokenService(tokenDecoderPort);
    }
}