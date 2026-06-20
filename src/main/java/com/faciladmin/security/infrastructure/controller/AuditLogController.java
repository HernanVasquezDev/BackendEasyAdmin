package com.faciladmin.security.infrastructure.controller;

import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/security/audit-logs")
public class AuditLogController {

    @GetMapping("/{tenantId}")
    public ApiResponse<Object> getAuditLogs(@PathVariable String tenantId) {
        // Delegation to RecordAuditLogUseCase / query use case at development stage.
        return ApiResponse.ok(null);
    }
}
