package com.faciladmin.ai.domain.model;

import java.util.Map;

/**
 * Aggregated business context (profile + analytics results) assembled by the
 * Context Builder and handed to Gemini. Gemini never queries tables directly;
 * it only receives this already-computed context.
 */
public record BusinessContext(String tenantId, Map<String, Object> profileSnapshot,
                               Map<String, Object> analyticsSnapshot) {
}
