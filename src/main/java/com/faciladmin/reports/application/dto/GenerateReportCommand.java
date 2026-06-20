package com.faciladmin.reports.application.dto;

import com.faciladmin.reports.domain.model.ReportType;

public record GenerateReportCommand(String tenantId, ReportType type, String analyticsView) {
}
