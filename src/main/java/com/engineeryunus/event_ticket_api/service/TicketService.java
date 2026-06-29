package com.engineeryunus.event_ticket_api.service;

import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.event_ticket_api.model.Ticket;
import com.engineeryunus.event_ticket_api.repository.EventRepository;
import com.engineeryunus.event_ticket_api.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EventRepository eventRepository;

    public TicketService(TicketRepository ticketRepository, EventRepository eventRepository) {
        this.ticketRepository = ticketRepository;
        this.eventRepository = eventRepository;
    }

    @Transactional
    public Ticket buyTicket(Long eventId, String attendeeName, String attendeeEmail) {
        // 1. Etkinlik var mı kontrolü
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Etkinlik bulunamadı!"));

        // 2. Bilet kalmış mı kontrolü (Stok/Kapasite Kontrolü)
        if (event.getAvailableTickets() <= 0) {
            throw new RuntimeException("Maalesef bu etkinlik için biletler tükendi!");
        }

        // 3. Stoktan bir bilet düş ve etkinliği veritabanında güncelle
        event.setAvailableTickets(event.getAvailableTickets() - 1);
        eventRepository.save(event);

        // 4. Yeni bilet kaydı oluştur ve kaydet
        Ticket ticket = new Ticket();
        ticket.setEvent(event);
        ticket.setAttendeeName(attendeeName);
        ticket.setAttendeeEmail(attendeeEmail);

        return ticketRepository.save(ticket);
    }
}