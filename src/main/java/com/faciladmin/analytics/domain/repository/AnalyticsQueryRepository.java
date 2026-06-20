package com.faciladmin.analytics.domain.repository;

import com.faciladmin.analytics.domain.model.*;

import java.util.List;

/**
 * Domain port for SQL-based analytical aggregations.
 * Per architectural policy (SQL -> Analytics -> Gemini), all KPI computation
 * happens here via SQL/JPQL projections - never inside Gemini.
 */
public interface AnalyticsQueryRepository {

    ProfitabilityAnalysis getProfitabilityAnalysis(String tenantId);

    CashFlowAnalysis getCashFlowAnalysis(String tenantId);

    InventoryHealth getInventoryHealth(String tenantId);

    List<ProductPerformance> getBestSellingProducts(String tenantId, int limit);

    List<ProductPerformance> getLowRotationProducts(String tenantId, int limit);

    BreakEvenAnalysis getBreakEvenAnalysis(String tenantId);
}
