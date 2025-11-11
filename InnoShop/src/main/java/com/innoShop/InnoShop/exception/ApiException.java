package com.innoShop.InnoShop.exception;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}