package com.faciladmin.security.domain.service;

import com.faciladmin.security.domain.model.Permission;
import com.faciladmin.security.domain.model.Role;

/**
 * Domain port to evaluate whether a given role grants a given permission (RBAC).
 */
public interface PermissionEvaluator {

    boolean hasPermission(Role role, Permission permission);
}
