package com.faciladmin.inventory.application.mapper;

import com.faciladmin.inventory.application.dto.ProductDto;
import com.faciladmin.inventory.domain.model.Product;
import com.faciladmin.inventory.infrastructure.persistence.ProductEntity;
import com.faciladmin.shared.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper extends EntityMapper<Product, ProductEntity, ProductDto> {
}
