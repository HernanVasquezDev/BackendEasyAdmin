package com.faciladmin.analytics.application.dto;

import java.util.List;
import java.util.UUID;

public record InventoryHealthDto(List<UUID> lowStockProductIds, List<UUID> overstockedProductIds,
                                  double healthScore) {
}
