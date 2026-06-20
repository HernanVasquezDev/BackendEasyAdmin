package com.faciladmin.finance.infrastructure.persistence;

import com.faciladmin.finance.application.mapper.FinancialMovementMapper;
import com.faciladmin.finance.domain.model.FinancialMovement;
import com.faciladmin.finance.domain.repository.FinancialMovementRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class FinancialMovementRepositoryAdapter implements FinancialMovementRepository {

    private final FinancialMovementJpaRepository jpaRepository;
    private final FinancialMovementMapper mapper;

    public FinancialMovementRepositoryAdapter(FinancialMovementJpaRepository jpaRepository,
                                               FinancialMovementMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<FinancialMovement> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<FinancialMovement> findByTenantId(String tenantId) {
        return jpaRepository.findByTenantId(tenantId).stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public FinancialMovement save(FinancialMovement movement) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(movement)));
    }
}
