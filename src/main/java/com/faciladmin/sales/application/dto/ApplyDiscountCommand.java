package com.faciladmin.sales.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ApplyDiscountCommand(UUID saleId, BigDecimal percentage, String reason) {
}
