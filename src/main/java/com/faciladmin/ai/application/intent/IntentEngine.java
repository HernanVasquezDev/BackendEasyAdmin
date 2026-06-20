package com.faciladmin.ai.application.intent;

import com.faciladmin.ai.domain.model.Intent;

/**
 * Classifies the raw user message into a structured Intent
 * (ANALYTICS, RECOMMENDATION, ACTION, REPORT, QUESTION).
 */
public interface IntentEngine {

    Intent classify(String tenantId, String rawMessage);
}
