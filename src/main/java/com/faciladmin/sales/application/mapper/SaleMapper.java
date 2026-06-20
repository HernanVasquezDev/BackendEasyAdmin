package com.faciladmin.sales.application.mapper;

import com.faciladmin.sales.application.dto.SaleDto;
import com.faciladmin.sales.domain.model.Sale;
import com.faciladmin.sales.infrastructure.persistence.SaleEntity;
import com.faciladmin.shared.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaleMapper extends EntityMapper<Sale, SaleEntity, SaleDto> {
}
