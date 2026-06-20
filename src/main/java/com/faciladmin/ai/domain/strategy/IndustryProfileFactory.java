package com.faciladmin.ai.domain.strategy;

import com.faciladmin.business.domain.model.IndustryType;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Factory selecting the correct RecommendationStrategy implementation
 * based on the BusinessProfile's IndustryType.
 */
@Component
public class IndustryProfileFactory {

    private final Map<IndustryType, RecommendationStrategy> strategies;

    public IndustryProfileFactory(RetailStrategy retailStrategy, RestaurantStrategy restaurantStrategy,
                                   AgricultureStrategy agricultureStrategy, PigFarmStrategy pigFarmStrategy) {
        this.strategies = Map.of(
                IndustryType.RETAIL, retailStrategy,
                IndustryType.RESTAURANT, restaurantStrategy,
                IndustryType.AGRICULTURE, agricultureStrategy,
                IndustryType.PIG_FARM, pigFarmStrategy
        );
    }

    public RecommendationStrategy getStrategy(IndustryType industryType) {
        RecommendationStrategy strategy = strategies.get(industryType);
        if (strategy == null) {
            throw new IllegalArgumentException("No recommendation strategy registered for: " + industryType);
        }
        return strategy;
    }
}
