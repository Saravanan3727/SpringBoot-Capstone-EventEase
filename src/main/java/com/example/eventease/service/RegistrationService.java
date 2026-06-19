package com.example.eventease.service;

import com.example.eventease.entity.Registration;

import java.util.List;

public interface RegistrationService {

    Registration registerUser(Long userId, Long eventId);

    List<Registration> getRegistrationsByEvent(Long eventId);
}