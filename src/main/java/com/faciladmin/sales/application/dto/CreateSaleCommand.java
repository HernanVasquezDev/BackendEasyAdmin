package com.faciladmin.sales.application.dto;

import java.util.List;
import java.util.UUID;

public record CreateSaleCommand(String tenantId, List<SaleItemCommand> items) {

    public record SaleItemCommand(UUID productId, int quantity) {
    }
}
