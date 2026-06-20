package com.faciladmin.sales.infrastructure.controller;

import com.faciladmin.sales.application.dto.ApplyDiscountCommand;
import com.faciladmin.sales.application.dto.CreateSaleCommand;
import com.faciladmin.sales.application.dto.SaleDto;
import com.faciladmin.sales.application.usecase.ApplyDiscountUseCase;
import com.faciladmin.sales.application.usecase.CreateSaleUseCase;
import com.faciladmin.sales.application.usecase.ListSalesUseCase;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sales")
public class SaleController {

    private final CreateSaleUseCase createSaleUseCase;
    private final ApplyDiscountUseCase applyDiscountUseCase;
    private final ListSalesUseCase listSalesUseCase;

    public SaleController(CreateSaleUseCase createSaleUseCase, ApplyDiscountUseCase applyDiscountUseCase,
                           ListSalesUseCase listSalesUseCase) {
        this.createSaleUseCase = createSaleUseCase;
        this.applyDiscountUseCase = applyDiscountUseCase;
        this.listSalesUseCase = listSalesUseCase;
    }

    @PostMapping
    public ApiResponse<SaleDto> create(@RequestBody CreateSaleCommand command) {
        return ApiResponse.ok(createSaleUseCase.execute(command));
    }

    @PostMapping("/discount")
    public ApiResponse<SaleDto> applyDiscount(@RequestBody ApplyDiscountCommand command) {
        return ApiResponse.ok(applyDiscountUseCase.execute(command));
    }

    @GetMapping("/{tenantId}")
    public ApiResponse<List<SaleDto>> list(@PathVariable String tenantId) {
        return ApiResponse.ok(listSalesUseCase.execute(tenantId));
    }
}
