package com.faciladmin.security.domain.model;

import java.time.Instant;
import java.util.UUID;

/**
 * Immutable record of a sensitive action performed in the system, including AI-driven actions.
 */
public class AuditLog {

    private final UUID id;
    private final String tenantId;
    private final UUID userId;
    private final String action;
    private final String resource;
    private final String details;
    private final Instant timestamp;

    public AuditLog(UUID id, String tenantId, UUID userId, String action, String resource,
                     String details, Instant timestamp) {
        this.id = id;
        this.tenantId = tenantId;
        this.userId = userId;
        this.action = action;
        this.resource = resource;
        this.details = details;
        this.timestamp = timestamp;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getAction() {
        return action;
    }

    public String getResource() {
        return resource;
    }

    public String getDetails() {
        return details;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
