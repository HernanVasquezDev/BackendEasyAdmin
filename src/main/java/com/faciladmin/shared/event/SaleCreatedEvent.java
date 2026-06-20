package com.faciladmin.shared.event;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Published when a new sale is registered in the sales module.
 */
public class SaleCreatedEvent extends AbstractDomainEvent {

    private final UUID saleId;
    private final BigDecimal totalAmount;

    public SaleCreatedEvent(String tenantId, UUID saleId, BigDecimal totalAmount) {
        super(tenantId);
        this.saleId = saleId;
        this.totalAmount = totalAmount;
    }

    public UUID getSaleId() {
        return saleId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}
