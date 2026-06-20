package com.faciladmin.sales.domain.repository;

import com.faciladmin.sales.domain.model.Sale;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SaleRepository {

    Optional<Sale> findById(UUID id);

    List<Sale> findByTenantId(String tenantId);

    Sale save(Sale sale);
}
