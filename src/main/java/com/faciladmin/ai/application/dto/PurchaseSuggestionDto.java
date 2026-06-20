package com.faciladmin.ai.application.dto;

import java.util.UUID;

public record PurchaseSuggestionDto(UUID productId, int suggestedQuantity, String rationale) {
}
