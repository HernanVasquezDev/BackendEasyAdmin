package com.faciladmin.ai.application.orchestrator;

import com.faciladmin.ai.domain.model.AIResponse;

/**
 * Entry point for the AI flow:
 * User -> AI Orchestrator -> Intent Engine -> Context Builder ->
 * Analytics Use Cases -> ERP Modules -> PostgreSQL -> Gemini -> Response.
 */
public interface AIOrchestrator {

    AIResponse handle(String tenantId, String userMessage);
}
