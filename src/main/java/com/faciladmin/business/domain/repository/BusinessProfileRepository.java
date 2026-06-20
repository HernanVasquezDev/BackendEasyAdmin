package com.faciladmin.business.domain.repository;

import com.faciladmin.business.domain.model.BusinessProfile;

import java.util.Optional;
import java.util.UUID;

public interface BusinessProfileRepository {

    Optional<BusinessProfile> findById(UUID id);

    Optional<BusinessProfile> findByTenantId(String tenantId);

    BusinessProfile save(BusinessProfile businessProfile);
}
