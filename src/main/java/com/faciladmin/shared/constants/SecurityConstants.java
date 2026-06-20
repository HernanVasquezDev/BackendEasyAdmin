package com.faciladmin.shared.constants;

public final class SecurityConstants {

    private SecurityConstants() {
    }

    public static final String AUTH_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String REFRESH_TOKEN_COOKIE = "refresh_token";
    public static final long ACCESS_TOKEN_EXPIRATION_MS = 15 * 60 * 1000L;
    public static final long REFRESH_TOKEN_EXPIRATION_MS = 7 * 24 * 60 * 60 * 1000L;
}
