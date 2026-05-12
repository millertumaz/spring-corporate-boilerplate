package com.corporate.boilerplate.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "boilerplate.security.jwt")
public record JwtProperties(
        String secret,
        long expirationMs
) {
    public JwtProperties {
        if (secret == null || secret.isBlank()) {
            secret = "default-secret-change-in-production-must-be-256-bits";
        }
        if (expirationMs <= 0) {
            expirationMs = 86_400_000L; // 24h
        }
    }
}
