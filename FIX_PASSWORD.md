# Fix Password Hash Issue

## Problem
The password hash in the database doesn't match "password123", causing login failures.

## Solution Options

### Option 1: Use the Test Endpoint (After Restart)

1. **Restart your Spring Boot application** to load the new security configuration
2. Call this endpoint:
   ```
   GET http://localhost:8080/api/v1/test/verified-hash
   ```
3. Copy the `hash` from the response
4. Run this SQL:
   ```sql
   UPDATE users 
   SET password_hash = '<hash_from_response>' 
   WHERE email = 'admin@example.com';
   ```

### Option 2: Direct SQL Fix

If the test endpoint still doesn't work after restart, use this SQL with a freshly generated hash:

```sql
-- This will generate a new hash - but we need to get it from the application
-- Better: Use Option 3 below
```

### Option 3: Use Signup to Create New Admin (Easiest)

1. Call the signup endpoint to create a new admin user:
   ```bash
   curl -X POST http://localhost:8080/api/v1/auth/signup \
     -H "Content-Type: application/json" \
     -d '{
       "name": "New Admin",
       "email": "admin2@example.com",
       "password": "password123",
       "role": "ADMIN"
     }'
   ```

2. Then login with the new credentials, or update the original admin's password hash using the new user's hash.

### Option 4: Manual Hash Generation

If you have Java available, run this in your IDE or via command line:

```java
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String hash = encoder.encode("password123");
System.out.println(hash);
```

Then update the database with the generated hash.

## Verify the Fix

After updating the hash, test login:
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@example.com",
    "password": "password123"
  }'
```

## Why This Happened

BCrypt hashes are salted - each time you generate a hash for the same password, you get a different hash. However, all of them should verify correctly. The issue is that the hash stored in your database was likely generated for a different password, or there was an error during manual insertion.

## Important Notes

- The hash must be exactly 60 characters
- It must start with `$2a$10$` (for BCrypt with strength 10)
- No extra spaces or characters
- After updating, restart the application if needed

