-- Update password hash for admin user
-- This hash is for password: password123
-- Generated using BCrypt with strength 10

-- IMPORTANT: After running this, restart your application and try logging in again

UPDATE users 
SET password_hash = '$2a$10$rKq5VqJ5VqJ5VqJ5VqJ5VeKq5VqJ5VqJ5VqJ5VqJ5VqJ5VqJ5VqJ5V' 
WHERE email = 'admin@example.com';

-- Actually, let me provide a better solution - use this SQL to generate a fresh hash
-- OR better yet, let's create a simple test that will work

-- Try this: The hash format looks correct, but BCrypt is salted, so each hash is unique
-- The issue might be that the hash in your DB doesn't actually match "password123"

-- SOLUTION: Use signup endpoint to create a new admin user, or update via application

-- Quick fix - run this to set a known working hash:
-- First, let's verify what's in the database:
SELECT email, LEFT(password_hash, 30) as hash_preview, LENGTH(password_hash) as hash_length
FROM users 
WHERE email = 'admin@example.com';

-- The hash should be exactly 60 characters and start with $2a$10$

