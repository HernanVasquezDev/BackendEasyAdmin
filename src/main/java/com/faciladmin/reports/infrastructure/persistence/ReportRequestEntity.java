package com.faciladmin.reports.infrastructure.persistence;

import com.faciladmin.reports.domain.model.ReportType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "report_requests", schema = "reports")
public class ReportRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportType type;

    @Column(name = "source_analytics_view")
    private String sourceAnalyticsView;

    protected ReportRequestEntity() {
    }
}
