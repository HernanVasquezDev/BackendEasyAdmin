package com.faciladmin.analytics.infrastructure.controller;

import com.faciladmin.analytics.application.dto.*;
import com.faciladmin.analytics.application.usecase.*;
import com.faciladmin.shared.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    private final GetProfitabilityAnalysisUseCase getProfitabilityAnalysisUseCase;
    private final GetCashFlowAnalysisUseCase getCashFlowAnalysisUseCase;
    private final GetInventoryHealthUseCase getInventoryHealthUseCase;
    private final GetBestSellingProductsUseCase getBestSellingProductsUseCase;
    private final GetLowRotationProductsUseCase getLowRotationProductsUseCase;
    private final GetBreakEvenAnalysisUseCase getBreakEvenAnalysisUseCase;

    public AnalyticsController(GetProfitabilityAnalysisUseCase getProfitabilityAnalysisUseCase,
                                GetCashFlowAnalysisUseCase getCashFlowAnalysisUseCase,
                                GetInventoryHealthUseCase getInventoryHealthUseCase,
                                GetBestSellingProductsUseCase getBestSellingProductsUseCase,
                                GetLowRotationProductsUseCase getLowRotationProductsUseCase,
                                GetBreakEvenAnalysisUseCase getBreakEvenAnalysisUseCase) {
        this.getProfitabilityAnalysisUseCase = getProfitabilityAnalysisUseCase;
        this.getCashFlowAnalysisUseCase = getCashFlowAnalysisUseCase;
        this.getInventoryHealthUseCase = getInventoryHealthUseCase;
        this.getBestSellingProductsUseCase = getBestSellingProductsUseCase;
        this.getLowRotationProductsUseCase = getLowRotationProductsUseCase;
        this.getBreakEvenAnalysisUseCase = getBreakEvenAnalysisUseCase;
    }

    @GetMapping("/{tenantId}/profitability")
    public ApiResponse<ProfitabilityAnalysisDto> profitability(@PathVariable String tenantId) {
        return ApiResponse.ok(getProfitabilityAnalysisUseCase.execute(tenantId));
    }

    @GetMapping("/{tenantId}/cash-flow")
    public ApiResponse<CashFlowAnalysisDto> cashFlow(@PathVariable String tenantId) {
        return ApiResponse.ok(getCashFlowAnalysisUseCase.execute(tenantId));
    }

    @GetMapping("/{tenantId}/inventory-health")
    public ApiResponse<InventoryHealthDto> inventoryHealth(@PathVariable String tenantId) {
        return ApiResponse.ok(getInventoryHealthUseCase.execute(tenantId));
    }

    @GetMapping("/{tenantId}/best-selling-products")
    public ApiResponse<List<ProductPerformanceDto>> bestSelling(@PathVariable String tenantId,
                                                                  @RequestParam(defaultValue = "10") int limit) {
        return ApiResponse.ok(getBestSellingProductsUseCase.execute(new ProductRankingQuery(tenantId, limit)));
    }

    @GetMapping("/{tenantId}/low-rotation-products")
    public ApiResponse<List<ProductPerformanceDto>> lowRotation(@PathVariable String tenantId,
                                                                  @RequestParam(defaultValue = "10") int limit) {
        return ApiResponse.ok(getLowRotationProductsUseCase.execute(new ProductRankingQuery(tenantId, limit)));
    }

    @GetMapping("/{tenantId}/break-even")
    public ApiResponse<BreakEvenAnalysisDto> breakEven(@PathVariable String tenantId) {
        return ApiResponse.ok(getBreakEvenAnalysisUseCase.execute(tenantId));
    }
}
