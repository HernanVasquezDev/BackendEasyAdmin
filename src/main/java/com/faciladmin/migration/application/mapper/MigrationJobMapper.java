package com.faciladmin.migration.application.mapper;

import com.faciladmin.migration.application.dto.MigrationJobDto;
import com.faciladmin.migration.domain.model.MigrationJob;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MigrationJobMapper {

    MigrationJobDto toDto(MigrationJob migrationJob);
}
