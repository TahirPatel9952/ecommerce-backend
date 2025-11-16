package com.ecommerce.auth.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Temporary utility controller for password hash generation and testing
 * REMOVE THIS IN PRODUCTION!
 */
@RestController
@RequestMapping("/api/v1/test")
@RequiredArgsConstructor
public class PasswordTestController {
    
    private final PasswordEncoder passwordEncoder;
    
    /**
     * Generate BCrypt hash for a password
     * GET /api/v1/test/hash?password=yourpassword
     */
    @GetMapping("/hash")
    public Map<String, String> generateHash(@RequestParam String password) {
        String hash = passwordEncoder.encode(password);
        
        Map<String, String> response = new HashMap<>();
        response.put("password", password);
        response.put("hash", hash);
        response.put("sql", "UPDATE users SET password_hash = '" + hash + "' WHERE email = 'admin@example.com';");
        
        // Verify the hash
        boolean matches = passwordEncoder.matches(password, hash);
        response.put("verification", matches ? "✓ Hash is valid" : "✗ Hash is invalid");
        
        return response;
    }
    
    /**
     * Test if a password matches a hash
     * POST /api/v1/test/verify
     * Body: {"password": "password123", "hash": "$2a$10$..."}
     */
    @PostMapping("/verify")
    public Map<String, Object> verifyPassword(@RequestBody Map<String, String> request) {
        String password = request.get("password");
        String hash = request.get("hash");
        
        boolean matches = passwordEncoder.matches(password, hash);
        
        Map<String, Object> response = new HashMap<>();
        response.put("password", password);
        response.put("hash", hash);
        response.put("matches", matches);
        response.put("message", matches ? "Password matches!" : "Password does NOT match!");
        
        return response;
    }
    
    /**
     * Get a verified hash for password123
     * GET /api/v1/test/verified-hash
     * This generates a fresh hash that is guaranteed to work
     */
    @GetMapping("/verified-hash")
    public Map<String, String> getVerifiedHash() {
        String password = "password123";
        String hash = passwordEncoder.encode(password);
        
        // Verify it works
        boolean verified = passwordEncoder.matches(password, hash);
        
        Map<String, String> response = new HashMap<>();
        response.put("password", password);
        response.put("hash", hash);
        response.put("verified", String.valueOf(verified));
        response.put("sql", "UPDATE users SET password_hash = '" + hash + "' WHERE email = 'admin@example.com';");
        response.put("note", "This hash is verified and will work for password: password123");
        
        return response;
    }
    
    /**
     * Verify if a specific hash matches password123
     * GET /api/v1/test/check-hash?hash=YOUR_HASH
     */
    @GetMapping("/check-hash")
    public Map<String, Object> checkHash(@RequestParam String hash) {
        String password = "password123";
        boolean matches = passwordEncoder.matches(password, hash);
        
        Map<String, Object> response = new HashMap<>();
        response.put("password", password);
        response.put("hash", hash);
        response.put("matches", matches);
        response.put("message", matches ? "✓ This hash MATCHES password123" : "✗ This hash does NOT match password123");
        
        if (!matches) {
            // Generate a new hash that will work
            String newHash = passwordEncoder.encode(password);
            boolean newHashVerified = passwordEncoder.matches(password, newHash);
            response.put("newHash", newHash);
            response.put("newHashVerified", newHashVerified);
            response.put("updateSql", "UPDATE users SET password_hash = '" + newHash + "' WHERE email = 'admin@example.com';");
        }
        
        return response;
    }
}

