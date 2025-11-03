package com.blog.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UnauthorizedException extends RuntimeException {

    private String username;

    public UnauthorizedException(String username) {
        super(String.format("Unauthorized access attempt for username: %s", username));
        this.username = username;
    }

    public UnauthorizedException(String message, String username) {
        super(message);
        this.username = username;
    }
}
