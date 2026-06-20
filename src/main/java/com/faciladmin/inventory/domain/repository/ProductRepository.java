package com.faciladmin.inventory.domain.repository;

import com.faciladmin.inventory.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

    Optional<Product> findById(UUID id);

    List<Product> findByTenantId(String tenantId);

    Product save(Product product);
}
