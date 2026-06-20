package com.faciladmin.ai.infrastructure.vertex;

import com.faciladmin.config.VertexAIConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Creates the Vertex AI SDK client bean(s) used by GeminiClient implementations,
 * bound to project/location/model properties from VertexAIConfig.
 */
@Configuration
public class VertexAIClientConfig {

    private final VertexAIConfig vertexAIConfig;

    public VertexAIClientConfig(VertexAIConfig vertexAIConfig) {
        this.vertexAIConfig = vertexAIConfig;
    }

    @Bean
    public Object vertexAIClient() {
        // Vertex AI SDK client initialization to be implemented at development stage.
        throw new UnsupportedOperationException("To be implemented");
    }
}
