package com.engineeryunus.service;

import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.event_ticket_api.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    // Constructor Injection: Repository'yi servise bağlar
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // Tüm etkinlikleri getiren metod
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Yeni etkinlik oluşturan metod
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }
}