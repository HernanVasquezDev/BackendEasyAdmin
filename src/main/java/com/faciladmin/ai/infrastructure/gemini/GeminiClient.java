package com.faciladmin.ai.infrastructure.gemini;

/**
 * Low-level adapter wrapping the Vertex AI SDK to call Gemini models.
 * Implements the GeminiPort domain contract.
 */
public interface GeminiClient {

    String generateContent(String systemPrompt, String userPrompt);

    String generateContentWithFunctionCalling(String systemPrompt, String userPrompt, Object[] functionDeclarations);
}
