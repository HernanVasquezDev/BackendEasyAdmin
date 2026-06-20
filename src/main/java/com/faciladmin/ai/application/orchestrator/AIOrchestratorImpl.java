package com.faciladmin.ai.application.orchestrator;

import com.faciladmin.ai.application.action.ActionEngine;
import com.faciladmin.ai.application.context.ContextBuilder;
import com.faciladmin.ai.application.insight.InsightGenerator;
import com.faciladmin.ai.application.intent.IntentEngine;
import com.faciladmin.ai.application.recommendation.RecommendationEngine;
import com.faciladmin.ai.domain.model.AIResponse;
import com.faciladmin.ai.domain.model.BusinessContext;
import com.faciladmin.ai.domain.model.Intent;
import com.faciladmin.ai.domain.service.GeminiPort;
import org.springframework.stereotype.Service;

@Service
public class AIOrchestratorImpl implements AIOrchestrator {

    private final IntentEngine intentEngine;
    private final ContextBuilder contextBuilder;
    private final InsightGenerator insightGenerator;
    private final RecommendationEngine recommendationEngine;
    private final ActionEngine actionEngine;
    private final GeminiPort geminiPort;

    public AIOrchestratorImpl(IntentEngine intentEngine, ContextBuilder contextBuilder,
                               InsightGenerator insightGenerator, RecommendationEngine recommendationEngine,
                               ActionEngine actionEngine, GeminiPort geminiPort) {
        this.intentEngine = intentEngine;
        this.contextBuilder = contextBuilder;
        this.insightGenerator = insightGenerator;
        this.recommendationEngine = recommendationEngine;
        this.actionEngine = actionEngine;
        this.geminiPort = geminiPort;
    }

    @Override
    public AIResponse handle(String tenantId, String userMessage) {
        Intent intent = intentEngine.classify(tenantId, userMessage);
        BusinessContext context = contextBuilder.build(tenantId, intent);
        // Orchestration of insight/recommendation/action/Gemini steps
        // to be implemented at development stage, following the documented AI flow.
        throw new UnsupportedOperationException("To be implemented");
    }
}
