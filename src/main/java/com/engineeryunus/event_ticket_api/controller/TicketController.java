package com.engineeryunus.event_ticket_api.controller;

import com.engineeryunus.event_ticket_api.model.Ticket;
import com.engineeryunus.event_ticket_api.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // Hem terminalden hem tarayıcıdan kolayca test edebilmek için GET isteği olarak tanımladık
    @GetMapping("/{eventId}/buy-ticket")
    public ResponseEntity<Ticket> buyTicket(
            @PathVariable Long eventId,
            @RequestParam String attendeeName,
            @RequestParam String attendeeEmail) {

        Ticket ticket = ticketService.buyTicket(eventId, attendeeName, attendeeEmail);
        return ResponseEntity.ok(ticket);
    }
}