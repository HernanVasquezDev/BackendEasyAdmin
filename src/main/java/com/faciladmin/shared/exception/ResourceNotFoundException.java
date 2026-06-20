package com.faciladmin.shared.exception;

public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String resource, Object identifier) {
        super("RESOURCE_NOT_FOUND", resource + " not found with identifier: " + identifier);
    }
}
