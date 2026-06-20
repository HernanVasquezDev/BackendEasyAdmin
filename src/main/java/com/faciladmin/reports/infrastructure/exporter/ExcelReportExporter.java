package com.faciladmin.reports.infrastructure.exporter;

import com.faciladmin.reports.domain.model.ReportType;
import com.faciladmin.reports.domain.service.ReportExporter;
import org.springframework.stereotype.Component;

/**
 * Implemented using Apache POI.
 */
@Component
public class ExcelReportExporter implements ReportExporter {

    @Override
    public ReportType supports() {
        return ReportType.EXCEL;
    }

    @Override
    public byte[] export(Object analyticsData) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
