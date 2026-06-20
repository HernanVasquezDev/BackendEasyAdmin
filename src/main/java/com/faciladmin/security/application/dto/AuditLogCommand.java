package com.faciladmin.security.application.dto;

import java.util.UUID;

public record AuditLogCommand(String tenantId, UUID userId, String action, String resource, String details) {
}
