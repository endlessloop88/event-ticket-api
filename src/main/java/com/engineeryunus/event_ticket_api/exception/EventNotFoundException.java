package com.engineeryunus.event_ticket_api.exception;

public final class EventNotFoundException extends BaseException {
    public EventNotFoundException(Long id) {
        super("Etkinlik bulunamadı! ID: " + id, "EVENT_NOT_FOUND");
    }
}