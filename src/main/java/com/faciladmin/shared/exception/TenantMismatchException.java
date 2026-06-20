package com.faciladmin.shared.exception;

/**
 * Thrown when an operation attempts to access a resource outside the current tenant scope.
 */
public class TenantMismatchException extends BusinessException {

    public TenantMismatchException(String tenantId) {
        super("TENANT_MISMATCH", "Operation not allowed for tenant: " + tenantId);
    }
}
