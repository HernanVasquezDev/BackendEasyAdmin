package com.faciladmin.sales.application.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record SaleDto(UUID id, List<SaleItemDto> items, BigDecimal totalAmount,
                       BigDecimal discountAmount, Instant createdAt) {

    public record SaleItemDto(UUID productId, int quantity, BigDecimal unitPrice) {
    }
}
