package com.faciladmin.migration.application.dto;

import com.faciladmin.migration.domain.model.MigrationJob;

import java.time.Instant;
import java.util.UUID;

public record MigrationJobDto(UUID id, String sourceSystem, MigrationJob.Status status, Instant startedAt) {
}
