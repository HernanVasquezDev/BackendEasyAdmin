package com.faciladmin.finance.application.usecase;

import com.faciladmin.finance.application.dto.FinancialMovementDto;
import com.faciladmin.finance.application.dto.RegisterIncomeCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface RegisterIncomeUseCase extends UseCase<RegisterIncomeCommand, FinancialMovementDto> {
}
