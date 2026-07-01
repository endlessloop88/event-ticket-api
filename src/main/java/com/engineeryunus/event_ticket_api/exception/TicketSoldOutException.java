package com.engineeryunus.event_ticket_api.exception;

public final class TicketSoldOutException extends BaseException {
    public TicketSoldOutException(Long eventId) {
        super("Bu etkinlik için biletler tükendi! Etkinlik ID: " + eventId, "TICKET_SOLD_OUT");
    }
}