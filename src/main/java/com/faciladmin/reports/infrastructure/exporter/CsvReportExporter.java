package com.faciladmin.reports.infrastructure.exporter;

import com.faciladmin.reports.domain.model.ReportType;
import com.faciladmin.reports.domain.service.ReportExporter;
import org.springframework.stereotype.Component;

@Component
public class CsvReportExporter implements ReportExporter {

    @Override
    public ReportType supports() {
        return ReportType.CSV;
    }

    @Override
    public byte[] export(Object analyticsData) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
