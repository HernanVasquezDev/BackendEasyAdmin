package com.faciladmin.finance.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class FinancialMovement {

    private final UUID id;
    private final String tenantId;
    private MovementType type;
    private BigDecimal amount;
    private String category;
    private String description;
    private final Instant occurredAt;

    public FinancialMovement(UUID id, String tenantId, MovementType type, BigDecimal amount,
                              String category, String description, Instant occurredAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.occurredAt = occurredAt;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public MovementType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
