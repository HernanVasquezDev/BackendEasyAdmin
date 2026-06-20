package com.faciladmin.analytics.application.dto;

import java.math.BigDecimal;

public record CashFlowAnalysisDto(BigDecimal totalIncome, BigDecimal totalExpense, BigDecimal netCashFlow) {
}
