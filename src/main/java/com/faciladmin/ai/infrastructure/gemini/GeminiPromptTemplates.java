package com.faciladmin.ai.infrastructure.gemini;

/**
 * Centralized prompt templates used when calling Gemini, keeping prompt
 * engineering concerns isolated from orchestration logic.
 */
public final class GeminiPromptTemplates {

    private GeminiPromptTemplates() {
    }

    public static final String SYSTEM_PROMPT_BASE =
            "You are FacilAdmin's AI Business Copilot. You explain, summarize, "
                    + "converse, prioritize and generate action plans based only on the "
                    + "structured business context provided. You never invent metrics.";
}
