package com.faciladmin.inventory.application.usecase;

import com.faciladmin.inventory.application.dto.ProductDto;
import com.faciladmin.shared.usecase.UseCase;

import java.util.List;

public interface ListProductsUseCase extends UseCase<String, List<ProductDto>> {
}
