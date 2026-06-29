package com.engineeryunus.event_ticket_api.repository;

import com.engineeryunus.event_ticket_api.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
}