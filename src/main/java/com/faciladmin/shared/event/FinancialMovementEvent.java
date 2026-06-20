package com.faciladmin.shared.event;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Published whenever a financial movement (income or expense) is recorded.
 */
public class FinancialMovementEvent extends AbstractDomainEvent {

    public enum MovementType {
        INCOME,
        EXPENSE
    }

    private final UUID movementId;
    private final MovementType type;
    private final BigDecimal amount;

    public FinancialMovementEvent(String tenantId, UUID movementId, MovementType type, BigDecimal amount) {
        super(tenantId);
        this.movementId = movementId;
        this.type = type;
        this.amount = amount;
    }

    public UUID getMovementId() {
        return movementId;
    }

    public MovementType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
