package com.re.session8.model.custom_exception;

public class MarginViolationException extends RuntimeException {
    public MarginViolationException(String message) {
        super(message);
    }
}
