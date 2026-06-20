package com.faciladmin.security.domain.service;

import java.util.UUID;

/**
 * Domain port for recording audit trail entries. Must be invoked before/after
 * every AI-driven or sensitive user action, per architectural policy.
 */
public interface AuditService {

    void record(String tenantId, UUID userId, String action, String resource, String details);
}
