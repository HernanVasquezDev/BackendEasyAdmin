package com.faciladmin.ai.domain.service;

import com.faciladmin.ai.domain.model.BusinessContext;

/**
 * Domain port towards Gemini. Per architectural policy, Gemini only explains,
 * summarizes, converses, prioritizes and generates action plans - it never
 * queries tables, computes KPIs, or performs aggregations directly.
 */
public interface GeminiPort {

    String generateExplanation(String prompt, BusinessContext context);

    String generateActionPlan(String goal, BusinessContext context);
}
