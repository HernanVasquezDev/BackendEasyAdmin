package com.faciladmin.inventory.application.dto;

import java.util.UUID;

public record UpdateStockCommand(UUID productId, int quantityDelta, String reason) {
}
