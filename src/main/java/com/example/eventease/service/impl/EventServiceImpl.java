package com.example.eventease.service.impl;

import com.example.eventease.entity.Event;
import com.example.eventease.exception.BadRequestException;
import com.example.eventease.repository.EventRepository;
import com.example.eventease.service.EventService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    /*
     * FIX 1: Replaced field-level @Autowired annotation with constructor-based dependency injection.
     * Constructor injection is the recommended Spring Boot practice because it allows for easier unit testing
     * (dependency mocking) and guarantees that the service bean is never instantiated in an invalid/uninitialized state.
     */
    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event createEvent(Event event) {
        /*
         * FIX 2: Added a defensive check to prevent NullPointerException if the input event is null.
         */
        if (event == null) {
            throw new BadRequestException("Event details cannot be null");
        }

        /*
         * FIX 3: Fixed the logic error in the original check `event.getTitle().length() < 0`.
         * A string's length can never be less than zero. Instead, we check if the title is null
         * or empty/blank (whitespace-only), which is the correct way to validate string titles.
         */
        if (event.getTitle() == null || event.getTitle().trim().isEmpty()) {
            /*
             * FIX 4: Replaced the generic `RuntimeException` (or `IllegalArgumentException`) with a specific
             * custom `BadRequestException`. This allows our global controller advice to map validation failures
             * to HTTP 400 Bad Request with clean, formatted error responses.
             */
            throw new BadRequestException("Event title cannot be empty or blank");
        }

        return eventRepository.save(event);
    }
}