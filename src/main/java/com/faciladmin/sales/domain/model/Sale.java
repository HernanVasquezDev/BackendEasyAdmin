package com.faciladmin.sales.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class Sale {

    private final UUID id;
    private final String tenantId;
    private List<SaleItem> items;
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private final Instant createdAt;

    public Sale(UUID id, String tenantId, List<SaleItem> items, BigDecimal totalAmount,
                BigDecimal discountAmount, Instant createdAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.items = items;
        this.totalAmount = totalAmount;
        this.discountAmount = discountAmount;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public List<SaleItem> getItems() {
        return items;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
