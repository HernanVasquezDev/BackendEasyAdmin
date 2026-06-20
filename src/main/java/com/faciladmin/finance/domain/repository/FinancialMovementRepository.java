package com.faciladmin.finance.domain.repository;

import com.faciladmin.finance.domain.model.FinancialMovement;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FinancialMovementRepository {

    Optional<FinancialMovement> findById(UUID id);

    List<FinancialMovement> findByTenantId(String tenantId);

    FinancialMovement save(FinancialMovement movement);
}
