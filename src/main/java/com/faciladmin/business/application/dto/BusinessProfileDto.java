package com.faciladmin.business.application.dto;

import com.faciladmin.business.domain.model.BusinessSize;
import com.faciladmin.business.domain.model.IndustryType;

import java.util.List;
import java.util.UUID;

public record BusinessProfileDto(UUID id, String tenantId, String businessName, IndustryType industryType,
                                  BusinessSize businessSize, String country, String currency,
                                  List<String> goals, String description) {
}
