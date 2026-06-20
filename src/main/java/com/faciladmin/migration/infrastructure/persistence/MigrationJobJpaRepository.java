package com.faciladmin.migration.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MigrationJobJpaRepository extends JpaRepository<MigrationJobEntity, UUID> {
}
