package com.faciladmin.reports.application.usecase;

import com.faciladmin.reports.application.dto.GenerateReportCommand;
import com.faciladmin.reports.application.dto.ReportDto;
import com.faciladmin.shared.usecase.UseCase;

public interface GenerateReportUseCase extends UseCase<GenerateReportCommand, ReportDto> {
}
