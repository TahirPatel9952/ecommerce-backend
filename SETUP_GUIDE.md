# Backend Setup Guide

## Prerequisites Check ✅

- ✅ Java 23.0.2 (compatible with Java 17+ requirement)
- ✅ Maven 3.9.11
- ✅ PostgreSQL 17 (installed and running)

## Database Setup

The application requires a PostgreSQL database named `ecommerce_db`. 

### Option 1: Create Database Manually

1. Open PowerShell or Command Prompt
2. Navigate to PostgreSQL bin directory:
   ```powershell
   cd "C:\Program Files\PostgreSQL\17\bin"
   ```
3. Run psql:
   ```powershell
   .\psql.exe -U postgres
   ```
4. Enter your PostgreSQL password when prompted
5. Create the database:
   ```sql
   CREATE DATABASE ecommerce_db;
   ```
6. Exit psql:
   ```sql
   \q
   ```

### Option 2: Use the Setup Script

Run the provided PowerShell script:
```powershell
cd backend
.\setup-database.ps1
```

This script will prompt you for your PostgreSQL password and create the database automatically.

## Configuration

The application uses these default database settings:
- **Database**: `ecommerce_db`
- **Username**: `postgres`
- **Password**: `postgres` (default, may need to change)

If your PostgreSQL password is different, set the `DB_PASSWORD` environment variable:

```powershell
$env:DB_PASSWORD = "your_password_here"
```

## Running the Backend

### Option 1: Using Maven (Recommended)

```powershell
cd backend
mvn spring-boot:run
```

### Option 2: Using the Run Script

```powershell
cd backend
.\run-backend.ps1
```

### Option 3: Build and Run JAR

```powershell
cd backend
mvn clean package
java -jar target/bag-mop-platform-1.0.0.jar
```

## Access Points

Once the backend is running:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/actuator/health

## Troubleshooting

### Database Connection Error

If you see a database connection error:
1. Verify PostgreSQL is running:
   ```powershell
   Get-Service -Name "*postgres*"
   ```
2. Check if the database exists:
   ```powershell
   cd "C:\Program Files\PostgreSQL\17\bin"
   .\psql.exe -U postgres -c "\l" | Select-String "ecommerce"
   ```
3. Verify your password matches the `DB_PASSWORD` environment variable

### Port Already in Use

If port 8080 is already in use:
1. Change the port in `application.yml`:
   ```yaml
   server:
     port: 8081
   ```
2. Or set environment variable:
   ```powershell
   $env:SERVER_PORT = "8081"
   ```

## Default Admin User

After the first run, a default admin user is created:
- **Email**: `admin@example.com`
- **Password**: `admin123`

**⚠️ IMPORTANT**: Change this password in production!

