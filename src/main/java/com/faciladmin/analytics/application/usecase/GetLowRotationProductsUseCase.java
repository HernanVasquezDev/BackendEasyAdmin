package com.faciladmin.analytics.application.usecase;

import com.faciladmin.analytics.application.dto.ProductPerformanceDto;
import com.faciladmin.analytics.application.dto.ProductRankingQuery;
import com.faciladmin.shared.usecase.UseCase;

import java.util.List;

public interface GetLowRotationProductsUseCase extends UseCase<ProductRankingQuery, List<ProductPerformanceDto>> {
}
