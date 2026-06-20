package com.faciladmin.security.domain.repository;

import com.faciladmin.security.domain.model.AuditLog;

import java.util.List;

public interface AuditLogRepository {

    AuditLog save(AuditLog auditLog);

    List<AuditLog> findByTenantId(String tenantId);
}
