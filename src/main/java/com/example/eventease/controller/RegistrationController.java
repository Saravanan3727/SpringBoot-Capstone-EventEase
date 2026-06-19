package com.example.eventease.controller;

import com.example.eventease.dto.RegistrationDTO;
import com.example.eventease.entity.Registration;
import com.example.eventease.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Registration registerUser(@Valid @RequestBody RegistrationDTO dto) {
        return registrationService.registerUser(dto.getUserId(), dto.getEventId());
    }

    @GetMapping("/event/{eventId}")
    public List<Registration> getRegistrations(@PathVariable Long eventId) {
        return registrationService.getRegistrationsByEvent(eventId);
    }
}