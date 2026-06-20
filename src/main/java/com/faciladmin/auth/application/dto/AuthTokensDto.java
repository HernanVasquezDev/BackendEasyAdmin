package com.faciladmin.auth.application.dto;

public record AuthTokensDto(String accessToken, String refreshToken, long expiresInMs) {
}
