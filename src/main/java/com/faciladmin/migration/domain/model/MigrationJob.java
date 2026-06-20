package com.faciladmin.migration.domain.model;

import java.time.Instant;
import java.util.UUID;

public class MigrationJob {

    public enum Status {
        PENDING,
        RUNNING,
        COMPLETED,
        FAILED
    }

    private final UUID id;
    private final String tenantId;
    private final String sourceSystem;
    private Status status;
    private final Instant startedAt;

    public MigrationJob(UUID id, String tenantId, String sourceSystem, Status status, Instant startedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.sourceSystem = sourceSystem;
        this.status = status;
        this.startedAt = startedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public String getSourceSystem() {
        return sourceSystem;
    }

    public Status getStatus() {
        return status;
    }

    public Instant getStartedAt() {
        return startedAt;
    }
}
