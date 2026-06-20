package com.faciladmin.migration.domain.repository;

import com.faciladmin.migration.domain.model.MigrationJob;

import java.util.Optional;
import java.util.UUID;

public interface MigrationJobRepository {

    MigrationJob save(MigrationJob job);

    Optional<MigrationJob> findById(UUID id);
}
