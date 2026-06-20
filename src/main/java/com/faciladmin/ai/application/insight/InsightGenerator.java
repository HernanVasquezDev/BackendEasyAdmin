package com.faciladmin.ai.application.insight;

import com.faciladmin.ai.domain.model.BusinessContext;

import java.util.List;

/**
 * Detects business problems/opportunities from already-computed analytics
 * (e.g. low margin, negative cash flow, low rotation inventory).
 */
public interface InsightGenerator {

    List<String> detectInsights(BusinessContext context);
}
