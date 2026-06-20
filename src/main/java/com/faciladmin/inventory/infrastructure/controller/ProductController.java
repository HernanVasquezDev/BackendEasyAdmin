package com.faciladmin.inventory.infrastructure.controller;

import com.faciladmin.inventory.application.dto.CreateProductCommand;
import com.faciladmin.inventory.application.dto.ProductDto;
import com.faciladmin.inventory.application.dto.UpdateStockCommand;
import com.faciladmin.inventory.application.usecase.CreateProductUseCase;
import com.faciladmin.inventory.application.usecase.ListProductsUseCase;
import com.faciladmin.inventory.application.usecase.UpdateStockUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final UpdateStockUseCase updateStockUseCase;
    private final ListProductsUseCase listProductsUseCase;

    public ProductController(CreateProductUseCase createProductUseCase, UpdateStockUseCase updateStockUseCase,
                              ListProductsUseCase listProductsUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.updateStockUseCase = updateStockUseCase;
        this.listProductsUseCase = listProductsUseCase;
    }

    @PostMapping
    public ApiResponse<ProductDto> create(@RequestBody CreateProductCommand command) {
        return ApiResponse.ok(createProductUseCase.execute(command));
    }

    @PatchMapping("/stock")
    public ApiResponse<ProductDto> updateStock(@RequestBody UpdateStockCommand command) {
        return ApiResponse.ok(updateStockUseCase.execute(command));
    }

    @GetMapping("/{tenantId}")
    public ApiResponse<List<ProductDto>> list(@PathVariable String tenantId) {
        return ApiResponse.ok(listProductsUseCase.execute(tenantId));
    }
}
