package com.faciladmin.ai.domain.model;

import java.util.List;

/**
 * Final response composed for the user: a Gemini-generated explanation plus
 * any structured recommendations or executed action results.
 */
public record AIResponse(String message, List<AIRecommendation> recommendations, List<ActionResult> actionResults) {
}
