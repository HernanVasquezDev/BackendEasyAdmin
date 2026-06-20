package com.faciladmin.auth.domain.model;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

/**
 * Domain model representing an authenticated platform user, scoped to a tenant (business).
 */
public class User {

    private final UUID id;
    private final String tenantId;
    private String email;
    private String passwordHash;
    private String fullName;
    private Set<String> roles;
    private boolean enabled;
    private final Instant createdAt;

    public User(UUID id, String tenantId, String email, String passwordHash, String fullName,
                Set<String> roles, boolean enabled, Instant createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.roles = roles;
        this.enabled = enabled;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
