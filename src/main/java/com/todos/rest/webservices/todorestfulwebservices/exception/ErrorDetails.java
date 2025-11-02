package com.todos.rest.webservices.todorestfulwebservices.exception;

import java.time.LocalDateTime;

public class ErrorDetails {
    private LocalDateTime timestamp;
    private String message;

    public ErrorDetails(LocalDateTime timestamp, String message) {
        this.timestamp = timestamp;
        this.message = message;
    }

    // getter ve setter
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
}
