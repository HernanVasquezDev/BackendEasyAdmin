package com.faciladmin.ai.application.context;

import com.faciladmin.ai.domain.model.BusinessContext;
import com.faciladmin.ai.domain.model.Intent;

/**
 * Builds the BusinessContext by invoking Analytics Use Cases and ERP modules,
 * strictly following the SQL -> Analytics -> Gemini flow before any Gemini call.
 */
public interface ContextBuilder {

    BusinessContext build(String tenantId, Intent intent);
}
