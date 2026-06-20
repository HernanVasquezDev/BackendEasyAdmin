package com.faciladmin.inventory.application.dto;

import java.math.BigDecimal;

public record CreateProductCommand(String tenantId, String sku, String name, String category,
                                    BigDecimal unitCost, BigDecimal unitPrice, int initialStock,
                                    int minStockThreshold) {
}
