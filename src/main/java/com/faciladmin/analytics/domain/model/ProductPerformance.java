package com.faciladmin.analytics.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductPerformance(UUID productId, String productName, BigDecimal unitsSold,
                                  BigDecimal revenueGenerated) {
}
