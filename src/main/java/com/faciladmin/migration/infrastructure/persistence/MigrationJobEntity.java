package com.faciladmin.migration.infrastructure.persistence;

import com.faciladmin.migration.domain.model.MigrationJob;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "migration_jobs", schema = "migration")
public class MigrationJobEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "source_system", nullable = false)
    private String sourceSystem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MigrationJob.Status status;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;

    protected MigrationJobEntity() {
    }
}
