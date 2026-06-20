package com.faciladmin.inventory.application.usecase;

import com.faciladmin.inventory.application.dto.ProductDto;
import com.faciladmin.inventory.application.dto.UpdateStockCommand;
import com.faciladmin.shared.usecase.UseCase;

public interface UpdateStockUseCase extends UseCase<UpdateStockCommand, ProductDto> {
}
