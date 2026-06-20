package com.faciladmin.ai.application.dto;

import java.util.UUID;

public record PurchaseSuggestionCommand(String tenantId, UUID productId) {
}
