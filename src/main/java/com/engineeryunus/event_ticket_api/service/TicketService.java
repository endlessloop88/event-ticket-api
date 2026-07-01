package com.engineeryunus.event_ticket_api.service;

import com.engineeryunus.event_ticket_api.exception.EventNotFoundException;
import com.engineeryunus.event_ticket_api.exception.TicketSoldOutException;
import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.event_ticket_api.model.Ticket;
import com.engineeryunus.event_ticket_api.repository.EventRepository;
import com.engineeryunus.event_ticket_api.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final EventRepository eventRepository;
    private final TicketRepository ticketRepository;

    public TicketService(EventRepository eventRepository, TicketRepository ticketRepository) {
        this.eventRepository = eventRepository;
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public synchronized Ticket buyTicket(Long eventId, String attendeeName, String attendeeEmail) {
        // 1. Etkinlik kontrolü (String mesaj değil, doğrudan eventId gönderiyoruz)
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EventNotFoundException(eventId));

        // 2. Kapasite kontrolü (Yine doğrudan eventId fırlatıyoruz)
        if (event.getAvailableCapacity() <= 0) {
            throw new TicketSoldOutException(eventId);
        }

        // 3. Kapasiteyi düşür ve güncelle
        event.setAvailableCapacity(event.getAvailableCapacity() - 1);
        eventRepository.save(event);

        // 4. Bileti oluştur
        Ticket ticket = new Ticket();
        ticket.setEvent(event);
        ticket.setAttendeeName(attendeeName);
        ticket.setAttendeeEmail(attendeeEmail);

        // 5. Kaydet ve döndür
        return ticketRepository.save(ticket);
    }
}