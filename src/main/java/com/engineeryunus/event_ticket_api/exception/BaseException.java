package com.engineeryunus.event_ticket_api.exception;

public abstract sealed class BaseException extends RuntimeException
        permits EventNotFoundException, TicketSoldOutException {

    private final String errorCode;

    protected BaseException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}