package com.faciladmin.ai.domain.strategy;

import com.faciladmin.ai.domain.model.AIRecommendation;
import com.faciladmin.ai.domain.model.BusinessContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AgricultureStrategy implements RecommendationStrategy {

    @Override
    public List<AIRecommendation> generateRecommendations(BusinessContext context) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
