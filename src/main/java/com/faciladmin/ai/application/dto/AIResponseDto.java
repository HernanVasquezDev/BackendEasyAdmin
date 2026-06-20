package com.faciladmin.ai.application.dto;

import java.util.List;

public record AIResponseDto(String message, List<RecommendationDto> recommendations,
                             List<ActionResultDto> actionResults) {

    public record RecommendationDto(String title, String description, int priority,
                                     List<String> suggestedActions) {
    }

    public record ActionResultDto(String actionName, boolean success, String resultSummary) {
    }
}
