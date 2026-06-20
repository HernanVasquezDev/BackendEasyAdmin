package com.faciladmin.ai.domain.strategy;

import com.faciladmin.ai.domain.model.AIRecommendation;
import com.faciladmin.ai.domain.model.BusinessContext;

import java.util.List;

/**
 * Strategy interface for generating industry-specific recommendations.
 * Concrete implementations encapsulate domain knowledge per IndustryType.
 */
public interface RecommendationStrategy {

    List<AIRecommendation> generateRecommendations(BusinessContext context);
}
