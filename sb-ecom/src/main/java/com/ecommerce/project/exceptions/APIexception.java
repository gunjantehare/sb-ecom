package com.ecommerce.project.exceptions;

public class APIexception extends RuntimeException{
    private static Long serialVersionUID = 1L;

    public APIexception() {
    }

    public APIexception(String message) {
        super(message);
    }
}
