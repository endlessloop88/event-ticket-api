package com.engineeryunus.event_ticket_api.service;

import com.engineeryunus.event_ticket_api.exception.EventNotFoundException;
import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.event_ticket_api.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // 1. Yeni bir etkinlik oluşturma (POST)
    public Event createEvent(Event event) {
        event.setAvailableCapacity(event.getTotalCapacity());
        return eventRepository.save(event);
    }

    // 2. Tüm etkinlikleri listeleme (GET)
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // 3. ID'ye göre belirli bir etkinliği getirme (GET)
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
    }
}