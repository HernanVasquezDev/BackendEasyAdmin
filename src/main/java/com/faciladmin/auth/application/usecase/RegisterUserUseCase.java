package com.faciladmin.auth.application.usecase;

import com.faciladmin.auth.application.dto.RegisterUserCommand;
import com.faciladmin.auth.application.dto.UserDto;
import com.faciladmin.shared.usecase.UseCase;

public interface RegisterUserUseCase extends UseCase<RegisterUserCommand, UserDto> {
}
