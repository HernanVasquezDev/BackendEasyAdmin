package com.faciladmin.reports.domain.repository;

import com.faciladmin.reports.domain.model.ReportRequest;

import java.util.Optional;
import java.util.UUID;

public interface ReportRepository {

    ReportRequest save(ReportRequest reportRequest);

    Optional<ReportRequest> findById(UUID id);
}
