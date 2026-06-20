package com.faciladmin.analytics.domain.model;

import java.util.List;
import java.util.UUID;

public record InventoryHealth(String tenantId, List<UUID> lowStockProductIds,
                               List<UUID> overstockedProductIds, double healthScore) {
}
