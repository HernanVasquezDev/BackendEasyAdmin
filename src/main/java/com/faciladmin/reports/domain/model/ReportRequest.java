package com.faciladmin.reports.domain.model;

import java.util.UUID;

/**
 * Reports only generate exportable representations of data already computed
 * by the Analytics module - no business logic lives here.
 */
public class ReportRequest {

    private final UUID id;
    private final String tenantId;
    private final ReportType type;
    private final String sourceAnalyticsView;

    public ReportRequest(UUID id, String tenantId, ReportType type, String sourceAnalyticsView) {
        this.id = id;
        this.tenantId = tenantId;
        this.type = type;
        this.sourceAnalyticsView = sourceAnalyticsView;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public ReportType getType() {
        return type;
    }

    public String getSourceAnalyticsView() {
        return sourceAnalyticsView;
    }
}
