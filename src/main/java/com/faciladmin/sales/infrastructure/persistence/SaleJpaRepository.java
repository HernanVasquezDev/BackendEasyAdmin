package com.faciladmin.sales.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SaleJpaRepository extends JpaRepository<SaleEntity, UUID> {

    List<SaleEntity> findByTenantId(String tenantId);
}
