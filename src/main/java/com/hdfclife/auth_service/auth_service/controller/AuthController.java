package com.hdfclife.auth_service.auth_service.controller;

import com.hdfclife.auth_service.auth_service.dto.NewAccessTokenResponse;
import com.hdfclife.auth_service.auth_service.dto.RefreshTokenRequest;
import com.hdfclife.auth_service.auth_service.model.*;
import com.hdfclife.auth_service.auth_service.service.AuthService;
import com.hdfclife.auth_service.auth_service.service.JwtBlacklistService;
import com.hdfclife.auth_service.auth_service.service.RefreshTokenService;
import com.hdfclife.auth_service.auth_service.util.JwtUtil;
import com.hdfclife.auth_service.auth_service.util.PasswordDecryptor;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/internal/auth")
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;
    private final JwtUtil jwtUtil;
    private final JwtBlacklistService jwtBlacklistService;
    private final RefreshTokenService refreshTokenService;
    // 👈 Use a single constructor with all dependencies
    public AuthController(AuthService authService, JwtUtil jwtUtil, JwtBlacklistService jwtBlacklistService, RefreshTokenService refreshTokenService) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
        this.jwtBlacklistService = jwtBlacklistService;
        this.refreshTokenService = refreshTokenService;
    }

//    @PostMapping("/login")
//    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
//        logger.info("Auth-service processing login for user: {}", loginRequest.getUsername());
//        String token = authService.login(loginRequest.getUsername(), loginRequest.getPassword());
//        return ResponseEntity.ok(new LoginResponse(token));
//    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        String decryptedPassword;
        try {
            decryptedPassword = PasswordDecryptor.decrypt(user.getPassword());
        } catch (Exception e) {
            logger.error("Password decryption failed for user: {}", user.getUsername(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid password format");
        }

        try {
            LoginResponse response = authService.login(user.getUsername(), decryptedPassword);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Login failed for user: {}", user.getUsername(), e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<NewAccessTokenResponse> refreshToken(@RequestBody RefreshTokenRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(token -> token.getUsername()) // <-- fixed line
                .map(username -> {
                    String newAccessToken = jwtUtil.generateToken(username);
                    return ResponseEntity.ok(new NewAccessTokenResponse(newAccessToken, requestRefreshToken));
                })
                .orElseThrow(() -> new RuntimeException("Refresh token is not in database!"));
    }


    @PostMapping("/logout")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<Map<String, String>> logout(@RequestHeader(value = "Authorization", required = false) String authorizationHeader) {
        logger.info("Attempting logout. Received Authorization header: {}", authorizationHeader != null ? "Present" : "Missing");

        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body(Map.of("error", "Authorization header is missing or invalid."));
        }

        String token = authorizationHeader.substring(7);

        try {
            // 1. Check if token is already blacklisted
            if (jwtBlacklistService.isTokenBlacklisted(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Token is already blacklisted."));
            }

            // 2. Extract username and validate token
            String username = jwtUtil.extractUsername(token);

            // 3. Invalidate access & refresh tokens
            authService.logout(username, token); // Handles refresh token too

            // 4. Blacklist access token
            jwtBlacklistService.blacklistToken(token);

            return ResponseEntity.ok(Map.of("message", "Logged out successfully."));
        } catch (Exception e) {
            logger.warn("Invalid token received during logout attempt: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid or expired token."));
        }
    }
}