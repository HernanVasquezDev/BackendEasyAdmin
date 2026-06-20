package com.faciladmin.ai.domain.model;

import java.util.Map;

public record Intent(IntentType type, String rawMessage, Map<String, Object> extractedParameters) {
}
