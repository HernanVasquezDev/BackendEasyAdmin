package com.faciladmin.reports.infrastructure.controller;

import com.faciladmin.reports.application.dto.GenerateReportCommand;
import com.faciladmin.reports.application.dto.ReportDto;
import com.faciladmin.reports.application.usecase.GenerateReportUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final GenerateReportUseCase generateReportUseCase;

    public ReportController(GenerateReportUseCase generateReportUseCase) {
        this.generateReportUseCase = generateReportUseCase;
    }

    @PostMapping
    public ApiResponse<ReportDto> generate(@RequestBody GenerateReportCommand command) {
        return ApiResponse.ok(generateReportUseCase.execute(command));
    }
}
