package com.faciladmin.analytics.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductPerformanceDto(UUID productId, String productName, BigDecimal unitsSold,
                                     BigDecimal revenueGenerated) {
}
