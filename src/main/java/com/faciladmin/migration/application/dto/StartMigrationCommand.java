package com.faciladmin.migration.application.dto;

public record StartMigrationCommand(String tenantId, String sourceSystem, byte[] payload) {
}
