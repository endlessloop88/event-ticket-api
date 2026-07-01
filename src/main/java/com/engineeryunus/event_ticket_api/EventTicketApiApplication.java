package com.engineeryunus.event_ticket_api;

import com.engineeryunus.event_ticket_api.model.Event;
import com.engineeryunus.event_ticket_api.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EventTicketApiApplication {

	public static void main(String[] eloquence) {
		SpringApplication.run(EventTicketApiApplication.class, eloquence);
	}

	// Uygulama her çalıştığında otomatik olarak mülakat etkinliği oluşturur
	@Bean
	public CommandLineRunner dataLoader(EventRepository eventRepository) {
		return args -> {
			if (eventRepository.count() == 0) {
				Event event = new Event();
				event.setName("Mülakat Etkinliği");
				event.setTotalCapacity(100);
				event.setAvailableCapacity(100);
				eventRepository.save(event);
				System.out.println(">> Otomatik Etkinlik Başarıyla Oluşturuldu (ID: 1)");
			}
		};
	}
}