package com.engineeryunus.event_ticket_api.controller;

import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.event_ticket_api.model.Ticket;
import com.engineeryunus.event_ticket_api.service.EventService;
import com.engineeryunus.event_ticket_api.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;
    private final TicketService ticketService;

    // Constructor Injection (Bağımlılıkları enjekte ediyoruz)
    public EventController(EventService eventService, TicketService ticketService) {
        this.eventService = eventService;
        this.ticketService = ticketService;
    }

    // 1. Yeni bir etkinlik oluşturma (POST)
    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        Event createdEvent = eventService.createEvent(event);
        return ResponseEntity.ok(createdEvent);
    }

    // 2. Tüm etkinlikleri listeleme (GET)
    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> events = eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }

    // 3. ID'ye göre belirli bir etkinliği getirme (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        Event event = eventService.getEventById(id);
        return ResponseEntity.ok(event);
    }

    // 4. Bir etkinlikten bilet satın alma işlemi (POST)
    @PostMapping("/{eventId}/buy-ticket")
    public ResponseEntity<Ticket> buyTicket(
            @PathVariable Long eventId,
            @RequestParam String attendeeName,
            @RequestParam String attendeeEmail) {

        Ticket ticket = ticketService.buyTicket(eventId, attendeeName, attendeeEmail);
        return ResponseEntity.ok(ticket);
    }
}