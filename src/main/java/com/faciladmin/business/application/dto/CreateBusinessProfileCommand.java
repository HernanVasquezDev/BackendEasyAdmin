package com.faciladmin.business.application.dto;

import com.faciladmin.business.domain.model.BusinessSize;
import com.faciladmin.business.domain.model.IndustryType;

import java.util.List;

public record CreateBusinessProfileCommand(String tenantId, String businessName, IndustryType industryType,
                                            BusinessSize businessSize, String country, String currency,
                                            List<String> goals, String description) {
}
