package com.faciladmin.migration.application.usecase;

import com.faciladmin.migration.application.dto.MigrationJobDto;
import com.faciladmin.migration.application.dto.StartMigrationCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface StartMigrationJobUseCase extends UseCase<StartMigrationCommand, MigrationJobDto> {
}
