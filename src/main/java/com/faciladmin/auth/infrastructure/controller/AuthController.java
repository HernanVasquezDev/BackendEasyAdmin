package com.faciladmin.auth.infrastructure.controller;

import com.faciladmin.auth.application.dto.AuthTokensDto;
import com.faciladmin.auth.application.dto.LoginCommand;
import com.faciladmin.auth.application.dto.RegisterUserCommand;
import com.faciladmin.auth.application.dto.UserDto;
import com.faciladmin.auth.application.usecase.LoginUseCase;
import com.faciladmin.auth.application.usecase.RefreshTokenUseCase;
import com.faciladmin.auth.application.usecase.RegisterUserUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final RefreshTokenUseCase refreshTokenUseCase;
    private final RegisterUserUseCase registerUserUseCase;

    public AuthController(LoginUseCase loginUseCase, RefreshTokenUseCase refreshTokenUseCase,
                           RegisterUserUseCase registerUserUseCase) {
        this.loginUseCase = loginUseCase;
        this.refreshTokenUseCase = refreshTokenUseCase;
        this.registerUserUseCase = registerUserUseCase;
    }

    @PostMapping("/login")
    public ApiResponse<AuthTokensDto> login(@RequestBody LoginCommand command) {
        return ApiResponse.ok(loginUseCase.execute(command));
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthTokensDto> refresh(@RequestParam String refreshToken) {
        return ApiResponse.ok(refreshTokenUseCase.execute(refreshToken));
    }

    @PostMapping("/register")
    public ApiResponse<UserDto> register(@RequestBody RegisterUserCommand command) {
        return ApiResponse.ok(registerUserUseCase.execute(command));
    }
}
