package com.example.eventease.service.impl;

import com.example.eventease.entity.Event;
import com.example.eventease.entity.Registration;
import com.example.eventease.entity.User;
import com.example.eventease.exception.BadRequestException;
import com.example.eventease.exception.ResourceNotFoundException;
import com.example.eventease.repository.EventRepository;
import com.example.eventease.repository.RegistrationRepository;
import com.example.eventease.repository.UserRepository;
import com.example.eventease.service.RegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    public RegistrationServiceImpl(RegistrationRepository registrationRepository,
                                   UserRepository userRepository,
                                   EventRepository eventRepository) {
        this.registrationRepository = registrationRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public Registration registerUser(Long userId, Long eventId) {
        if (userId == null || eventId == null) {
            throw new BadRequestException("User ID and Event ID must not be null");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + eventId));

        if (registrationRepository.existsByUserIdAndEventId(userId, eventId)) {
            throw new BadRequestException("User with ID " + userId + " is already registered for event with ID " + eventId);
        }

        Registration registration = new Registration();
        registration.setUser(user);
        registration.setEvent(event);
        registration.setRegistrationDate(LocalDate.now());

        return registrationRepository.save(registration);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Registration> getRegistrationsByEvent(Long eventId) {
        if (!eventRepository.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found with ID: " + eventId);
        }
        return registrationRepository.findByEventId(eventId);
    }
}