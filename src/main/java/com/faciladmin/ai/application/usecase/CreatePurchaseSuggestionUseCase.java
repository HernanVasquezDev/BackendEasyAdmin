package com.faciladmin.ai.application.usecase;

import com.faciladmin.ai.application.dto.PurchaseSuggestionCommand;
import com.faciladmin.ai.application.dto.PurchaseSuggestionDto;
import com.faciladmin.shared.usecase.UseCase;

/**
 * AI-driven action use case exposed via the Action Engine / Gemini Function Calling.
 */
public interface CreatePurchaseSuggestionUseCase extends UseCase<PurchaseSuggestionCommand, PurchaseSuggestionDto> {
}
