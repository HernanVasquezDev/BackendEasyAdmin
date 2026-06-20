package com.faciladmin.business.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BusinessProfileJpaRepository extends JpaRepository<BusinessProfileEntity, UUID> {

    Optional<BusinessProfileEntity> findByTenantId(String tenantId);
}
