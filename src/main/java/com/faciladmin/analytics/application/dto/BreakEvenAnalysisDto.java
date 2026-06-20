package com.faciladmin.analytics.application.dto;

import java.math.BigDecimal;

public record BreakEvenAnalysisDto(BigDecimal fixedCosts, BigDecimal variableCostPerUnit,
                                    BigDecimal pricePerUnit, BigDecimal breakEvenUnits) {
}
