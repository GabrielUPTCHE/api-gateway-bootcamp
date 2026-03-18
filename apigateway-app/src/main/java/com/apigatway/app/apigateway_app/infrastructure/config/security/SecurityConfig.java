package com.apigatway.app.apigateway_app.infrastructure.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import reactor.core.publisher.Mono;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(
            ServerHttpSecurity http,
            JwtSecurityContextRepository jwtSecurityContextRepository) {

        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
                .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
                // Inyectamos nuestro repositorio custom para extraer el JWT
                .securityContextRepository(jwtSecurityContextRepository)
                // Manejo de errores de autenticación
                .exceptionHandling(exceptionHandlingSpec -> exceptionHandlingSpec
                        .authenticationEntryPoint((swe, e) -> 
                            Mono.fromRunnable(() -> swe.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED))
                        )
                        .accessDeniedHandler((swe, e) -> 
                            Mono.fromRunnable(() -> swe.getResponse().setStatusCode(HttpStatus.FORBIDDEN))
                        )
                )
                // Reglas de autorización de rutas
                .authorizeExchange(exchanges -> exchanges
                        // Permitimos el login para que el MS-Persona pueda generar el token
                        .pathMatchers("/api/v1/auth/**").permitAll()
                        // Ejemplo: Solo administradores pueden tocar las rutas de tecnologías y capacidades
                        .pathMatchers(HttpMethod.POST, "/api/v1/tecnologias/**").hasRole("ADMIN")
                        .pathMatchers(HttpMethod.POST, "/api/v1/capacidades/**").hasRole("ADMIN")
                        // Cualquier otra petición debe estar al menos autenticada
                        .anyExchange().authenticated()
                )
                .build();
    }
}
