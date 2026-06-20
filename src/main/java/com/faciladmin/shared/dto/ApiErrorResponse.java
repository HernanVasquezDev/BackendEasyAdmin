package com.faciladmin.shared.dto;

import java.time.Instant;

/**
 * Standard error payload returned by GlobalExceptionHandler.
 */
public record ApiErrorResponse(String errorCode, String message, Instant timestamp) {
}
