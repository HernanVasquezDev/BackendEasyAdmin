package com.faciladmin.business.application.mapper;

import com.faciladmin.business.application.dto.BusinessProfileDto;
import com.faciladmin.business.domain.model.BusinessProfile;
import com.faciladmin.business.infrastructure.persistence.BusinessProfileEntity;
import com.faciladmin.shared.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BusinessProfileMapper extends EntityMapper<BusinessProfile, BusinessProfileEntity, BusinessProfileDto> {
}
