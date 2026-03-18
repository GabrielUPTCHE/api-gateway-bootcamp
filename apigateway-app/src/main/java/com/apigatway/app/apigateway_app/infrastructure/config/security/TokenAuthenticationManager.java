package com.apigatway.app.apigateway_app.infrastructure.config.security;

import lombok.RequiredArgsConstructor;

import java.util.Collections;

import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import com.apigatway.app.apigateway_app.application.ports.in.usecases.ValidateTokenUseCase;
import com.apigatway.app.apigateway_app.domain.model.Token;

import reactor.core.publisher.Mono;

@Component
public class TokenAuthenticationManager implements ReactiveAuthenticationManager {

    private final ValidateTokenUseCase validateTokenUseCase;

    public TokenAuthenticationManager(ValidateTokenUseCase validateTokenUseCase){
        this.validateTokenUseCase = validateTokenUseCase;
    }

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        return Mono.just(authentication.getCredentials().toString())
                .filter(validateTokenUseCase::isTokenValid)
                .map(token -> {
                    // Usamos el Record (acceso a métodos generados username() y role())
                    Token data = validateTokenUseCase.getToken(token);
                    return new UsernamePasswordAuthenticationToken(
                            data.username(),
                            token,
                            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + data.role()))
                    );
                });
    }
}
