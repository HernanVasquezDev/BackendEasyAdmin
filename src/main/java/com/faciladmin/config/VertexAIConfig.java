package com.faciladmin.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Binds GCP / Vertex AI connection properties (project, location, credentials).
 * Actual client bean creation lives in ai.infrastructure.vertex.
 */
@Configuration
@ConfigurationProperties(prefix = "faciladmin.vertex-ai")
public class VertexAIConfig {

    private String projectId;
    private String location;
    private String geminiModel;

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getGeminiModel() {
        return geminiModel;
    }

    public void setGeminiModel(String geminiModel) {
        this.geminiModel = geminiModel;
    }
}
