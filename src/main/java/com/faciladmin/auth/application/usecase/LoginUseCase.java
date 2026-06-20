package com.faciladmin.auth.application.usecase;

import com.faciladmin.auth.application.dto.AuthTokensDto;
import com.faciladmin.auth.application.dto.LoginCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface LoginUseCase extends UseCase<LoginCommand, AuthTokensDto> {
}
