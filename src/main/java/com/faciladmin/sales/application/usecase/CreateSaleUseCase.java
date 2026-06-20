package com.faciladmin.sales.application.usecase;

import com.faciladmin.sales.application.dto.CreateSaleCommand;
import com.faciladmin.sales.application.dto.SaleDto;
import com.faciladmin.shared.usecase.UseCase;

/**
 * Also exposed to the AI Action Engine via Gemini Function Calling.
 */
public interface CreateSaleUseCase extends UseCase<CreateSaleCommand, SaleDto> {
}
