package com.faciladmin.finance.application.usecase;

import com.faciladmin.finance.application.dto.FinancialMovementDto;
import com.faciladmin.finance.application.dto.RegisterExpenseCommand;
import com.faciladmin.shared.usecase.UseCase;

/**
 * Also exposed to the AI Action Engine via Gemini Function Calling.
 */
public interface RegisterExpenseUseCase extends UseCase<RegisterExpenseCommand, FinancialMovementDto> {
}
