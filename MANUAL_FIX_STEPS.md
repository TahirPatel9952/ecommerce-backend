# Manual Database Fix Steps

## The Warning You're Seeing

The warning about code page differences is **harmless** - it's just about character encoding. You can ignore it and proceed with the SQL commands.

## Step-by-Step Fix

### Step 1: Connect to PostgreSQL

```powershell
cd "C:\Program Files\PostgreSQL\17\bin"
.\psql.exe -U postgres
```

Enter your PostgreSQL password when prompted.

**Note**: The code page warning is normal and can be ignored.

### Step 2: Drop the Database

Once connected (you'll see `postgres=#`), run:

```sql
DROP DATABASE ecommerce_db;
```

If you get an error saying the database doesn't exist, that's fine - just continue.

### Step 3: Create the Database

```sql
CREATE DATABASE ecommerce_db;
```

You should see: `CREATE DATABASE`

### Step 4: Exit psql

```sql
\q
```

### Step 5: Run the Application

```powershell
cd "C:\Users\Admin\Documents\New folder\cursor\backend"
mvn spring-boot:run
```

## Alternative: Use the Script

Instead of manual steps, you can use the automated script:

```powershell
cd backend
.\fix-database-simple.ps1
```

This script will:
1. Prompt for your password
2. Drop the database (if exists)
3. Create a fresh database
4. Tell you when it's done

## Troubleshooting

### "database is being accessed by other users"

If you get this error, first disconnect all connections:

```sql
SELECT pg_terminate_backend(pid) 
FROM pg_stat_activity 
WHERE datname = 'ecommerce_db' AND pid <> pg_backend_pid();
```

Then try dropping again.

### "password authentication failed"

Make sure you're using the correct PostgreSQL password. If you forgot it, you may need to reset it in PostgreSQL configuration.

### Still having issues?

Run the application with debug to see more details:
```powershell
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

