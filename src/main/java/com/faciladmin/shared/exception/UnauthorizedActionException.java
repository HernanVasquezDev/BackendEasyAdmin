package com.faciladmin.shared.exception;

public class UnauthorizedActionException extends BusinessException {

    public UnauthorizedActionException(String action) {
        super("UNAUTHORIZED_ACTION", "Not authorized to perform action: " + action);
    }
}
