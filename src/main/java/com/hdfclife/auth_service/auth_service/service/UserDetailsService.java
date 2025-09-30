package com.hdfclife.auth_service.auth_service.service;

import com.hdfclife.auth_service.auth_service.model.UserDetails;
import com.hdfclife.auth_service.auth_service.repository.UserDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsService {

    private final UserDetailsRepository userRepository;

    public UserDetailsService(UserDetailsRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserDetails> getUserDetailsByUserId(Long userId) {
        return userRepository.findByUser_Id(userId);
    }

    public Optional<UserDetails> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public UserDetails saveUserDetails(UserDetails details) {
        return userRepository.save(details);
    }
}

