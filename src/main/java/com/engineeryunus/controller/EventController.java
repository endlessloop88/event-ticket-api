package com.engineeryunus.controller;

import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.service.EventService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@   RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<Event> getAll() {
        return eventService.getAllEvents();
    }

    @PostMapping
    public Event create(@RequestBody Event event) {
        return eventService.createEvent(event);
    }
}