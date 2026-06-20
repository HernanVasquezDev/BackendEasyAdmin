package com.faciladmin.business.infrastructure.persistence;

import com.faciladmin.business.application.mapper.BusinessProfileMapper;
import com.faciladmin.business.domain.model.BusinessProfile;
import com.faciladmin.business.domain.repository.BusinessProfileRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class BusinessProfileRepositoryAdapter implements BusinessProfileRepository {

    private final BusinessProfileJpaRepository jpaRepository;
    private final BusinessProfileMapper mapper;

    public BusinessProfileRepositoryAdapter(BusinessProfileJpaRepository jpaRepository, BusinessProfileMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<BusinessProfile> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<BusinessProfile> findByTenantId(String tenantId) {
        return jpaRepository.findByTenantId(tenantId).map(mapper::toDomain);
    }

    @Override
    public BusinessProfile save(BusinessProfile businessProfile) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(businessProfile)));
    }
}
