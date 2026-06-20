package com.faciladmin.auth.infrastructure.security;

import com.faciladmin.auth.domain.model.User;

/**
 * Port/adapter responsible for issuing and validating JWT access tokens.
 * Tokens are never stored in LocalStorage on the client; access tokens are short-lived
 * and refresh tokens are delivered through HttpOnly cookies.
 */
public interface JwtService {

    String generateAccessToken(User user);

    String generateRefreshToken(User user);

    boolean isTokenValid(String token);

    String extractUserId(String token);

    String extractTenantId(String token);
}
