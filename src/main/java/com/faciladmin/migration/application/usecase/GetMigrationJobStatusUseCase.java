package com.faciladmin.migration.application.usecase;

import com.faciladmin.migration.application.dto.MigrationJobDto;
import com.faciladmin.shared.usecase.UseCase;

import java.util.UUID;

public interface GetMigrationJobStatusUseCase extends UseCase<UUID, MigrationJobDto> {
}
