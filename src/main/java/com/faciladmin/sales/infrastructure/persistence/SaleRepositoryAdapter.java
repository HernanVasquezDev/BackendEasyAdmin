package com.faciladmin.sales.infrastructure.persistence;

import com.faciladmin.sales.application.mapper.SaleMapper;
import com.faciladmin.sales.domain.model.Sale;
import com.faciladmin.sales.domain.repository.SaleRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class SaleRepositoryAdapter implements SaleRepository {

    private final SaleJpaRepository jpaRepository;
    private final SaleMapper mapper;

    public SaleRepositoryAdapter(SaleJpaRepository jpaRepository, SaleMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Sale> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Sale> findByTenantId(String tenantId) {
        return jpaRepository.findByTenantId(tenantId).stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Sale save(Sale sale) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(sale)));
    }
}
