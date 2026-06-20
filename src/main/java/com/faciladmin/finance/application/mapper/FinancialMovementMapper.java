package com.faciladmin.finance.application.mapper;

import com.faciladmin.finance.application.dto.FinancialMovementDto;
import com.faciladmin.finance.domain.model.FinancialMovement;
import com.faciladmin.finance.infrastructure.persistence.FinancialMovementEntity;
import com.faciladmin.shared.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FinancialMovementMapper extends EntityMapper<FinancialMovement, FinancialMovementEntity, FinancialMovementDto> {
}
