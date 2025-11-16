# Flyway Checksum Mismatch Fix

## Problem
After modifying the migration file (adding `updated_at` to `audit_logs`), Flyway detected a checksum mismatch:
```
Migration checksum mismatch for migration version 1
-> Applied to database : 101910133
-> Resolved locally    : 110926115
```

## Solution Options

### Option 1: Repair Flyway Checksum (Quick Fix)

Run the repair script:
```powershell
cd backend
.\fix-flyway-checksum.ps1
```

Or manually update the checksum:
```powershell
cd "C:\Program Files\PostgreSQL\17\bin"
.\psql.exe -U postgres -d ecommerce_db
# Enter password, then:
UPDATE flyway_schema_history SET checksum = 110926115 WHERE version = '1';
\q
```

### Option 2: Drop and Recreate Database (Recommended for Development)

If you don't have important data:

```powershell
cd "C:\Program Files\PostgreSQL\17\bin"
.\psql.exe -U postgres
# Enter password, then:
DROP DATABASE ecommerce_db;
CREATE DATABASE ecommerce_db;
\q
```

Then run the application - Flyway will apply all migrations fresh.

### Option 3: Disable Flyway Validation (Not Recommended)

You can temporarily disable validation in `application.properties`:
```properties
spring.flyway.validate-on-migrate=false
```

**Warning**: This is not recommended as it can lead to schema inconsistencies.

## After Fixing

Run the application:
```powershell
cd backend
mvn spring-boot:run
```

## Why This Happened

Flyway tracks checksums of migration files to ensure they haven't been modified after being applied. When we added the `updated_at` column to the migration file, the checksum changed, causing this error.

## Best Practice

For future changes:
- Create a new migration file (e.g., `V3__add_updated_at_to_audit_logs.sql`) instead of modifying existing ones
- Or drop and recreate the database during development

