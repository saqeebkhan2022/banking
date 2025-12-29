package com.banking.statement_orchestrator_service.config;

import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import javax.crypto.SecretKey;

@Configuration
public class JwtConfig {

    private static final String SECRET = "CHANGE_THIS_TO_64_CHAR_RANDOM_SECRET_FOR_DEV_123456789012345678901234";

    @Bean
    public JwtDecoder jwtDecoder() {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
        return NimbusJwtDecoder.withSecretKey(key).build();
    }
}