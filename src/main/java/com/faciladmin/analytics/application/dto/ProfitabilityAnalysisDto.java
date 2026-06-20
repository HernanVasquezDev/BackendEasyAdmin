package com.faciladmin.analytics.application.dto;

import java.math.BigDecimal;

public record ProfitabilityAnalysisDto(BigDecimal totalRevenue, BigDecimal totalCost,
                                        BigDecimal grossMargin, BigDecimal marginPercentage) {
}
