package com.faciladmin.auth.application.usecase;

import com.faciladmin.auth.application.dto.AuthTokensDto;
import com.faciladmin.shared.usecase.UseCase;

public interface RefreshTokenUseCase extends UseCase<String, AuthTokensDto> {
}
