package com.faciladmin.analytics.domain.model;

import java.math.BigDecimal;

public record ProfitabilityAnalysis(String tenantId, BigDecimal totalRevenue, BigDecimal totalCost,
                                     BigDecimal grossMargin, BigDecimal marginPercentage) {
}
