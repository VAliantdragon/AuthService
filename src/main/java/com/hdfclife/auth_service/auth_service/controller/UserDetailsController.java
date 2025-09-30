package com.hdfclife.auth_service.auth_service.controller;

import com.hdfclife.auth_service.auth_service.model.UserDetails;
import com.hdfclife.auth_service.auth_service.service.UserDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-details")
public class UserDetailsController {
    private final UserDetailsService service;

    public UserDetailsController(UserDetailsService service) {
        this.service = service;
    }

    // Change path and return type to Optional<UserDetails> for a single user
    @GetMapping("/user/{userId}")
    public ResponseEntity<UserDetails> getUserDetails(@PathVariable Long userId) {
        return service.getUserDetailsByUserId(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/test")
    public String test() {
        return "UserDetails API is working!";
    }



}