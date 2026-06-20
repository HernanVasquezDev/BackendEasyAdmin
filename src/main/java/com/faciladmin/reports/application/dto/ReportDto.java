package com.faciladmin.reports.application.dto;

import com.faciladmin.reports.domain.model.ReportType;

import java.util.UUID;

public record ReportDto(UUID id, ReportType type, String downloadUrl) {
}
