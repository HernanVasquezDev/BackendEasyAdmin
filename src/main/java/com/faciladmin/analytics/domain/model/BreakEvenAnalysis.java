package com.faciladmin.analytics.domain.model;

import java.math.BigDecimal;

public record BreakEvenAnalysis(String tenantId, BigDecimal fixedCosts, BigDecimal variableCostPerUnit,
                                 BigDecimal pricePerUnit, BigDecimal breakEvenUnits) {
}
