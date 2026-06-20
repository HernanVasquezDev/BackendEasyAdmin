package com.faciladmin.finance.application.dto;

import java.math.BigDecimal;

public record RegisterExpenseCommand(String tenantId, BigDecimal amount, String category, String description) {
}
