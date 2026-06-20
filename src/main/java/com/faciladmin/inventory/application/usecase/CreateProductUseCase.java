package com.faciladmin.inventory.application.usecase;

import com.faciladmin.inventory.application.dto.CreateProductCommand;
import com.faciladmin.inventory.application.dto.ProductDto;
import com.faciladmin.shared.usecase.UseCase;

public interface CreateProductUseCase extends UseCase<CreateProductCommand, ProductDto> {
}
