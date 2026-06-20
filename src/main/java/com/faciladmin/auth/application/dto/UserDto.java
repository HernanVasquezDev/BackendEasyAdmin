package com.faciladmin.auth.application.dto;

import java.util.Set;
import java.util.UUID;

public record UserDto(UUID id, String email, String fullName, Set<String> roles, String tenantId) {
}
