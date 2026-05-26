package com.tradex.auth.exception;

public class UserBlockedException extends RuntimeException {

    public UserBlockedException(String message) {
        super(message);
    }
}