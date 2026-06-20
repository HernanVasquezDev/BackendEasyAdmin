package com.faciladmin.ai.application.usecase;

import com.faciladmin.ai.application.dto.AIResponseDto;
import com.faciladmin.ai.application.dto.AskAICommand;
import com.faciladmin.shared.usecase.UseCase;

public interface AskAIUseCase extends UseCase<AskAICommand, AIResponseDto> {
}
