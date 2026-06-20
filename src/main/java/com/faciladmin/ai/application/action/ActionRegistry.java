package com.faciladmin.ai.application.action;

import java.util.Set;

/**
 * Registry of action names exposed to Gemini Function Calling, mapped to the
 * underlying use cases: CreateSaleUseCase, RegisterExpenseUseCase,
 * ApplyDiscountUseCase, CreatePurchaseSuggestionUseCase.
 */
public interface ActionRegistry {

    Set<String> availableActions(String tenantId);
}
