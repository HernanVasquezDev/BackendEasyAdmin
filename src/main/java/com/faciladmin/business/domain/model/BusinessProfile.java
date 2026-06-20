package com.faciladmin.business.domain.model;

import java.util.List;
import java.util.UUID;

/**
 * Aggregate Root for the Business module.
 * Represents the business context that feeds the AI Orchestrator and Recommendation Engine.
 */
public class BusinessProfile {

    private final UUID id;
    private final String tenantId;
    private String businessName;
    private IndustryType industryType;
    private BusinessSize businessSize;
    private String country;
    private String currency;
    private List<String> goals;
    private String description;

    public BusinessProfile(UUID id, String tenantId, String businessName, IndustryType industryType,
                            BusinessSize businessSize, String country, String currency,
                            List<String> goals, String description) {
        this.id = id;
        this.tenantId = tenantId;
        this.businessName = businessName;
        this.industryType = industryType;
        this.businessSize = businessSize;
        this.country = country;
        this.currency = currency;
        this.goals = goals;
        this.description = description;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public IndustryType getIndustryType() {
        return industryType;
    }

    public BusinessSize getBusinessSize() {
        return businessSize;
    }

    public String getCountry() {
        return country;
    }

    public String getCurrency() {
        return currency;
    }

    public List<String> getGoals() {
        return goals;
    }

    public String getDescription() {
        return description;
    }
}
