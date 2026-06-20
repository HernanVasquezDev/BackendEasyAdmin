package com.faciladmin.finance.application.dto;

import com.faciladmin.finance.domain.model.MovementType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record FinancialMovementDto(UUID id, MovementType type, BigDecimal amount, String category,
                                    String description, Instant occurredAt) {
}
