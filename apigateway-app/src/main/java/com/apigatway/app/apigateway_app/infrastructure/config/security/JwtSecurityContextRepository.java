package com.apigatway.app.apigateway_app.infrastructure.config.security;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.security.web.server.context.ServerSecurityContextRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtSecurityContextRepository implements ServerSecurityContextRepository {

    private final TokenAuthenticationManager authenticationManager;

    public JwtSecurityContextRepository(TokenAuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Mono<Void> save(ServerWebExchange exchange, SecurityContext context) {
        return Mono.empty(); // Es stateless, no guardamos sesión en memoria
    }

    @Override
    public Mono<SecurityContext> load(ServerWebExchange exchange) {
        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String authToken = authHeader.substring(7);
            // Creamos una autenticación temporal solo con las credenciales (el token)
            Authentication auth = new UsernamePasswordAuthenticationToken(authToken, authToken);
            // Mandamos a validar al manager y creamos el contexto
            return authenticationManager.authenticate(auth)
                    .map(SecurityContextImpl::new);
        }
        
        return Mono.empty();
    }
}