# Database Fix Instructions

## Problem
The application failed to start with error:
```
Schema-validation: missing column [updated_at] in table [audit_logs]
```

## Solution Options

### Option 1: Drop and Recreate Database (Recommended for Development)

If you don't have important data, the easiest solution is to drop and recreate the database:

```powershell
# Connect to PostgreSQL
cd "C:\Program Files\PostgreSQL\17\bin"
.\psql.exe -U postgres

# Drop and recreate database
DROP DATABASE ecommerce_db;
CREATE DATABASE ecommerce_db;
\q
```

Then run the application again - Flyway will create all tables with the correct schema.

### Option 2: Add Missing Column Manually

If you have data you want to keep, add the missing column:

```powershell
# Connect to PostgreSQL
cd "C:\Program Files\PostgreSQL\17\bin"
.\psql.exe -U postgres -d ecommerce_db

# Add the missing column
ALTER TABLE audit_logs ADD COLUMN updated_at TIMESTAMP;
\q
```

### Option 3: Use the Fix Script

Run the provided PowerShell script:

```powershell
cd backend
.\fix-database.ps1
```

This script will:
1. Check if the table exists
2. Check if the column exists
3. Add the column if it's missing

## After Fixing

Once fixed, run the application:

```powershell
cd backend
mvn spring-boot:run
```

The application should now start successfully!

