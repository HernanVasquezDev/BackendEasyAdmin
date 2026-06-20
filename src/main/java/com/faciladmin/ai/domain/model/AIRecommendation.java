package com.faciladmin.ai.domain.model;

import java.util.List;

public record AIRecommendation(String title, String description, int priority, List<String> suggestedActions) {
}
