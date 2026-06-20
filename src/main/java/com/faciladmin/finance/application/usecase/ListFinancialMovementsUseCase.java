package com.faciladmin.finance.application.usecase;

import com.faciladmin.finance.application.dto.FinancialMovementDto;
import com.faciladmin.shared.usecase.UseCase;

import java.util.List;

public interface ListFinancialMovementsUseCase extends UseCase<String, List<FinancialMovementDto>> {
}
