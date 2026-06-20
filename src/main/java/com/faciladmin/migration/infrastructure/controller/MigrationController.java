package com.faciladmin.migration.infrastructure.controller;

import com.faciladmin.migration.application.dto.MigrationJobDto;
import com.faciladmin.migration.application.dto.StartMigrationCommand;
import com.faciladmin.migration.application.usecase.GetMigrationJobStatusUseCase;
import com.faciladmin.migration.application.usecase.StartMigrationJobUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/migration")
public class MigrationController {

    private final StartMigrationJobUseCase startMigrationJobUseCase;
    private final GetMigrationJobStatusUseCase getMigrationJobStatusUseCase;

    public MigrationController(StartMigrationJobUseCase startMigrationJobUseCase,
                                GetMigrationJobStatusUseCase getMigrationJobStatusUseCase) {
        this.startMigrationJobUseCase = startMigrationJobUseCase;
        this.getMigrationJobStatusUseCase = getMigrationJobStatusUseCase;
    }

    @PostMapping
    public ApiResponse<MigrationJobDto> start(@RequestBody StartMigrationCommand command) {
        return ApiResponse.ok(startMigrationJobUseCase.execute(command));
    }

    @GetMapping("/{jobId}")
    public ApiResponse<MigrationJobDto> status(@PathVariable UUID jobId) {
        return ApiResponse.ok(getMigrationJobStatusUseCase.execute(jobId));
    }
}
