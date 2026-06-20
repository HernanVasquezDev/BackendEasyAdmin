package com.faciladmin.auth.application.dto;

import java.util.Set;

public record RegisterUserCommand(String email, String password, String fullName,
                                   String tenantId, Set<String> roles) {
}
