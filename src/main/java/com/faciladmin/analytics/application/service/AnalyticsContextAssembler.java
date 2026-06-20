package com.faciladmin.analytics.application.service;

/**
 * Assembles the structured analytics context (already computed via SQL) that
 * is later handed to the AI module's Context Builder. This service never
 * performs computation itself - it only aggregates pre-computed results.
 */
public interface AnalyticsContextAssembler {

    Object assembleContext(String tenantId);
}
