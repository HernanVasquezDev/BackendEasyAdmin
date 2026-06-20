package com.faciladmin.business.domain.service;

import com.faciladmin.business.domain.model.BusinessProfile;

/**
 * Domain service providing business-context derived rules
 * (e.g. industry-specific defaults) to other modules, primarily AI.
 */
public interface BusinessContextService {

    BusinessProfile getContextFor(String tenantId);
}
