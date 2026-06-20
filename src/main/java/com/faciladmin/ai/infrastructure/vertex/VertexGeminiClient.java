package com.faciladmin.ai.infrastructure.vertex;

import com.faciladmin.ai.infrastructure.gemini.GeminiClient;
import org.springframework.stereotype.Component;

/**
 * Concrete GeminiClient implementation backed by the Vertex AI SDK / Gemini API.
 */
@Component
public class VertexGeminiClient implements GeminiClient {

    @Override
    public String generateContent(String systemPrompt, String userPrompt) {
        throw new UnsupportedOperationException("To be implemented");
    }

    @Override
    public String generateContentWithFunctionCalling(String systemPrompt, String userPrompt, Object[] functionDeclarations) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
