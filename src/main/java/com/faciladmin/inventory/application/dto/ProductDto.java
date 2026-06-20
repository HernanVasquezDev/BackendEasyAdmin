package com.faciladmin.inventory.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductDto(UUID id, String sku, String name, String category, BigDecimal unitCost,
                          BigDecimal unitPrice, int stockQuantity, int minStockThreshold) {
}
