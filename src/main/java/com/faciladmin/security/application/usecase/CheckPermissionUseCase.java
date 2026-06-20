package com.faciladmin.security.application.usecase;

import com.faciladmin.security.application.dto.PermissionCheckCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface CheckPermissionUseCase extends UseCase<PermissionCheckCommand, Boolean> {
}
