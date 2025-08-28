package com.banking.sharedlib.exception;

public abstract class BaseServiceException extends RuntimeException {
    private final int code;
    public BaseServiceException(String message) {
        super(message);
        this.code = 500;
    }
    protected BaseServiceException(String message, int code) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
