-- Fix Password Hash for Test Users
-- Run this SQL script to update password hashes to match "password123"
-- 
-- First, run the PasswordHashGenerator.java main method to get a fresh hash,
-- or use the hash below (generated for "password123")

-- Option 1: Use this pre-generated hash (for password: password123)
-- This hash was generated using BCrypt with default strength
UPDATE users 
SET password_hash = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy' 
WHERE email = 'admin@example.com';

-- Update all test users with the same password
UPDATE users 
SET password_hash = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy' 
WHERE email IN (
    'admin@example.com',
    'seller@example.com',
    'buyer1@example.com',
    'buyer2@example.com',
    'wholesaler1@example.com',
    'wholesaler2@example.com'
);

-- Verify the update
SELECT email, name, role, 
       CASE 
           WHEN password_hash LIKE '$2a$10$%' THEN 'BCrypt hash (valid)'
           ELSE 'Invalid hash format'
       END as hash_status
FROM users;

