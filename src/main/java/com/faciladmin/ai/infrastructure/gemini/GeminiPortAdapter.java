package com.faciladmin.ai.infrastructure.gemini;

import com.faciladmin.ai.domain.model.BusinessContext;
import com.faciladmin.ai.domain.service.GeminiPort;
import org.springframework.stereotype.Component;

/**
 * Adapter implementing the domain GeminiPort using the infrastructure GeminiClient.
 * Responsible only for explaining/summarizing/conversing/prioritizing/planning -
 * never for SQL queries, KPI computation, or aggregations.
 */
@Component
public class GeminiPortAdapter implements GeminiPort {

    private final GeminiClient geminiClient;

    public GeminiPortAdapter(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

    @Override
    public String generateExplanation(String prompt, BusinessContext context) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public String generateActionPlan(String goal, BusinessContext context) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
