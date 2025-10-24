package com.blog.exceptions;

public class AccessDeniedCustomException extends RuntimeException {

    public AccessDeniedCustomException(String message) {
        super(message);
    }

    public AccessDeniedCustomException() {
        super("You do not have permission to perform this operation.");
    }
}
