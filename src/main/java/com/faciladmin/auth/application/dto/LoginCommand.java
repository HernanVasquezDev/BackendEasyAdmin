package com.faciladmin.auth.application.dto;

public record LoginCommand(String email, String password, String tenantId) {
}
