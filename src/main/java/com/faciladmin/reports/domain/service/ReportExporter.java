package com.faciladmin.reports.domain.service;

import com.faciladmin.reports.domain.model.ReportType;

/**
 * Domain port implemented by format-specific infrastructure adapters
 * (PDF, Excel, CSV). No business logic, only export formatting.
 */
public interface ReportExporter {

    ReportType supports();

    byte[] export(Object analyticsData);
}
