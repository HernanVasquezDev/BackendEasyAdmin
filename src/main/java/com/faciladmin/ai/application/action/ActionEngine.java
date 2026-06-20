package com.faciladmin.ai.application.action;

import com.faciladmin.ai.domain.model.ActionResult;

import java.util.Map;

/**
 * Executes real system actions through Function Calling, delegating to the
 * relevant module use cases (sales, finance, inventory). Before executing
 * any action: validates permissions, validates tenant, and records an audit log.
 */
public interface ActionEngine {

    ActionResult execute(String tenantId, String actionName, Map<String, Object> parameters);
}
