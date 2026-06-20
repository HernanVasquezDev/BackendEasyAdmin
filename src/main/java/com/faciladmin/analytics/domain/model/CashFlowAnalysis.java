package com.faciladmin.analytics.domain.model;

import java.math.BigDecimal;

public record CashFlowAnalysis(String tenantId, BigDecimal totalIncome, BigDecimal totalExpense,
                                BigDecimal netCashFlow) {
}
