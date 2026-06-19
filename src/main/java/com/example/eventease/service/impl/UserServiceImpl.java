package com.example.eventease.service.impl;

import com.example.eventease.entity.User;
import com.example.eventease.exception.BadRequestException;
import com.example.eventease.repository.UserRepository;
import com.example.eventease.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        if (user == null) {
            throw new BadRequestException("User details cannot be null");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BadRequestException("Email already registered: " + user.getEmail());
        }
        return userRepository.save(user);
    }
}