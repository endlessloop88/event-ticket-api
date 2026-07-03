package com.engineeryunus.event_ticket_api.repository;

import com.engineeryunus.event_ticket_api.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // <-- Bu mutlaka olmalı
public interface EventRepository extends JpaRepository<Event, Long> {
}