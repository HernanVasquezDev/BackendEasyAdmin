package com.faciladmin.reports.infrastructure.exporter;

import com.faciladmin.reports.domain.model.ReportType;
import com.faciladmin.reports.domain.service.ReportExporter;
import org.springframework.stereotype.Component;

@Component
public class PdfReportExporter implements ReportExporter {

    @Override
    public ReportType supports() {
        return ReportType.PDF;
    }

    @Override
    public byte[] export(Object analyticsData) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
