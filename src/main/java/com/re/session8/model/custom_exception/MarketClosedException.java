package com.re.session8.model.custom_exception;

public class MarketClosedException
        extends RuntimeException {

    public MarketClosedException(
            String message
    ) {
        super(message);
    }
}