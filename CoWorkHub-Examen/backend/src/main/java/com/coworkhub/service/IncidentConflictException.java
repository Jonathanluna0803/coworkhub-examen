package com.coworkhub.service;

public class IncidentConflictException extends RuntimeException {
    private final String code;

    public IncidentConflictException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
