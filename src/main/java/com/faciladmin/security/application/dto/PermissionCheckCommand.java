package com.faciladmin.security.application.dto;

import com.faciladmin.security.domain.model.Permission;
import com.faciladmin.security.domain.model.Role;

public record PermissionCheckCommand(Role role, Permission permission) {
}
