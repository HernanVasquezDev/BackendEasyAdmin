package com.faciladmin.sales.domain.event;

import com.faciladmin.shared.event.AbstractDomainEvent;

import java.math.BigDecimal;
import java.util.UUID;

public class SaleDiscountAppliedEvent extends AbstractDomainEvent {

    private final UUID saleId;
    private final BigDecimal discountAmount;

    public SaleDiscountAppliedEvent(String tenantId, UUID saleId, BigDecimal discountAmount) {
        super(tenantId);
        this.saleId = saleId;
        this.discountAmount = discountAmount;
    }

    public UUID getSaleId() {
        return saleId;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }
}
