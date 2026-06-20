package com.faciladmin.finance.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FinancialMovementJpaRepository extends JpaRepository<FinancialMovementEntity, UUID> {

    List<FinancialMovementEntity> findByTenantId(String tenantId);
}
