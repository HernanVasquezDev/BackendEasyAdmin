package com.faciladmin.ai.infrastructure.controller;

import com.faciladmin.ai.application.dto.AIResponseDto;
import com.faciladmin.ai.application.dto.AskAICommand;
import com.faciladmin.ai.application.usecase.AskAIUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ai")
public class AIController {

    private final AskAIUseCase askAIUseCase;

    public AIController(AskAIUseCase askAIUseCase) {
        this.askAIUseCase = askAIUseCase;
    }

    @PostMapping("/ask")
    public ApiResponse<AIResponseDto> ask(@RequestBody AskAICommand command) {
        return ApiResponse.ok(askAIUseCase.execute(command));
    }
}
