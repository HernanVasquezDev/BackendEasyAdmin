package com.faciladmin.sales.application.usecase;

import com.faciladmin.sales.application.dto.SaleDto;
import com.faciladmin.shared.usecase.UseCase;

import java.util.List;

public interface ListSalesUseCase extends UseCase<String, List<SaleDto>> {
}
