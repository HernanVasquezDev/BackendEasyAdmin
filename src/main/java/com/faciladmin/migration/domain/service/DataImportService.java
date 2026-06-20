package com.faciladmin.migration.domain.service;

/**
 * Domain port for importing business data (products, sales, finance) from
 * external sources (legacy ERPs, spreadsheets) into FacilAdmin.
 */
public interface DataImportService {

    void importFrom(String sourceSystem, byte[] payload, String tenantId);
}
