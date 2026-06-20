package com.faciladmin.ai.application.recommendation;

import com.faciladmin.ai.domain.model.AIRecommendation;
import com.faciladmin.ai.domain.model.BusinessContext;

import java.util.List;

/**
 * Delegates to the appropriate RecommendationStrategy (via IndustryProfileFactory)
 * to produce industry-specific recommendations.
 */
public interface RecommendationEngine {

    List<AIRecommendation> recommend(BusinessContext context);
}
