package com.faciladmin.reports.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReportRequestJpaRepository extends JpaRepository<ReportRequestEntity, UUID> {
}
