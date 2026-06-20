package com.faciladmin.business.domain.event;

import com.faciladmin.business.domain.model.IndustryType;
import com.faciladmin.shared.event.AbstractDomainEvent;

import java.util.UUID;

public class BusinessProfileCreatedEvent extends AbstractDomainEvent {

    private final UUID businessProfileId;
    private final IndustryType industryType;

    public BusinessProfileCreatedEvent(String tenantId, UUID businessProfileId, IndustryType industryType) {
        super(tenantId);
        this.businessProfileId = businessProfileId;
        this.industryType = industryType;
    }

    public UUID getBusinessProfileId() {
        return businessProfileId;
    }

    public IndustryType getIndustryType() {
        return industryType;
    }
}
