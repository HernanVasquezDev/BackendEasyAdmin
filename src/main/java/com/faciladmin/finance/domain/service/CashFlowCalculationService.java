package com.faciladmin.finance.domain.service;

import java.math.BigDecimal;
import java.util.List;

import com.faciladmin.finance.domain.model.FinancialMovement;

public interface CashFlowCalculationService {

    BigDecimal calculateNetCashFlow(List<FinancialMovement> movements);
}
