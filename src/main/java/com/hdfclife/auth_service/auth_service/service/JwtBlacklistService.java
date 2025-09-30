package com.hdfclife.auth_service.auth_service.service;

import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class JwtBlacklistService {

    private static final Set<String> blacklistedTokens = ConcurrentHashMap.newKeySet();

    /**
     * Adds a token to the blacklist.
     * @param token The JWT to invalidate.
     */
    public static void blacklistToken(String token) {
        blacklistedTokens.add(token);
    }

    /**
     * Checks if a token is present in the blacklist.
     * @param token The JWT to check.
     * @return true if the token is blacklisted, false otherwise.
     */
    public static boolean isTokenBlacklisted(String token) {
        return blacklistedTokens.contains(token);
    }
}
