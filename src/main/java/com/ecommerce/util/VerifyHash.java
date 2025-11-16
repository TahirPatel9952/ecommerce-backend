package com.ecommerce.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Quick utility to verify if a hash matches password123
 * Run this to check your hash
 */
public class VerifyHash {
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String password = "password123";
        String hash = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy";
        
        boolean matches = encoder.matches(password, hash);
        
        System.out.println("Password: " + password);
        System.out.println("Hash: " + hash);
        System.out.println("Matches: " + matches);
        
        if (!matches) {
            System.out.println("\n✗ This hash does NOT match 'password123'");
            System.out.println("\nGenerating a new hash that WILL work:");
            String newHash = encoder.encode(password);
            boolean verified = encoder.matches(password, newHash);
            System.out.println("New Hash: " + newHash);
            System.out.println("Verified: " + verified);
            System.out.println("\nSQL to update:");
            System.out.println("UPDATE users SET password_hash = '" + newHash + "' WHERE email = 'admin@example.com';");
        } else {
            System.out.println("\n✓ This hash MATCHES 'password123'");
        }
    }
}

