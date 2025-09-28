package com.example.panditji.exception;

import java.time.Instant;

public class ApiError {
    private Instant timestamp;
    private String error;
    private String message;

    public ApiError() {
    }

    public ApiError(Instant t, String e, String m) {
        this.timestamp = t;
        this.error = e;
        this.message = m;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }
}