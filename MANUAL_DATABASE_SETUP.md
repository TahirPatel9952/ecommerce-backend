# Manual PostgreSQL Database Setup

## Step-by-Step Instructions

### Step 1: Open PostgreSQL Command Line

You have two options:

#### Option A: Using psql from Command Line
1. Open PowerShell or Command Prompt
2. Navigate to PostgreSQL bin directory:
   ```powershell
   cd "C:\Program Files\PostgreSQL\17\bin"
   ```
3. Connect to PostgreSQL:
   ```powershell
   .\psql.exe -U postgres
   ```
   (You'll be prompted for your PostgreSQL password)

#### Option B: Using pgAdmin (GUI)
1. Open pgAdmin 4 (usually in Start Menu)
2. Connect to your PostgreSQL server
3. Right-click on "Databases" → "Create" → "Database"

### Step 2: Create the Database

Once connected via psql, run:

```sql
CREATE DATABASE ecommerce_db;
```

Or if using pgAdmin:
- Database name: `ecommerce_db`
- Owner: `postgres`
- Click "Save"

### Step 3: Verify Database Creation

In psql, verify the database was created:
```sql
\l
```

You should see `ecommerce_db` in the list.

### Step 4: Exit psql (if using command line)
```sql
\q
```

### Step 5: Note Your PostgreSQL Credentials

You'll need these for the backend configuration:
- **Host**: `localhost`
- **Port**: `5432` (default)
- **Database**: `ecommerce_db`
- **Username**: `postgres` (or your custom username)
- **Password**: `[your_postgres_password]`

### Step 6: Configure Backend Connection

The backend will automatically:
1. Connect to the database using credentials from `application.yml`
2. Run Flyway migrations to create all tables
3. Seed initial data (categories, admin user)

**Default configuration** (in `application.yml`):
- Database URL: `jdbc:postgresql://localhost:5432/ecommerce_db`
- Username: `postgres`
- Password: `postgres`

**If your password is different**, set the environment variable:
```powershell
$env:DB_PASSWORD = "your_actual_password"
```

Or modify `application.yml` directly (not recommended for production).

## Troubleshooting

### Can't connect to PostgreSQL?
1. Check if PostgreSQL service is running:
   ```powershell
   Get-Service -Name "*postgres*"
   ```
2. Verify port 5432 is not blocked by firewall
3. Check PostgreSQL is listening on localhost:
   ```powershell
   netstat -an | Select-String "5432"
   ```

### Authentication failed?
- Make sure you're using the correct password
- Check `pg_hba.conf` if you need to modify authentication settings
- Default location: `C:\Program Files\PostgreSQL\17\data\pg_hba.conf`

### Database already exists?
If you get "database already exists" error, you can either:
1. Drop and recreate:
   ```sql
   DROP DATABASE ecommerce_db;
   CREATE DATABASE ecommerce_db;
   ```
2. Or just use the existing database (Flyway will handle migrations)

## Next Steps

After creating the database:
1. Set your `DB_PASSWORD` environment variable if needed
2. Run the backend: `mvn spring-boot:run`
3. The application will automatically:
   - Create all tables via Flyway migrations
   - Insert seed data
   - Start the API server

