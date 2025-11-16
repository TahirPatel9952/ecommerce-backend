# Quick Start Guide - Backend Setup

## ✅ Prerequisites Status

All prerequisites are installed and ready:
- ✅ **Java 23.0.2** (compatible with Java 17+ requirement)
- ✅ **Maven 3.9.11**
- ✅ **PostgreSQL 17** (installed and running)

## 🚀 Quick Start Steps

### Step 1: Create PostgreSQL Database

**Option A: Using psql (Command Line)**
```powershell
cd "C:\Program Files\PostgreSQL\17\bin"
.\psql.exe -U postgres
# Enter your PostgreSQL password when prompted
# Then run:
CREATE DATABASE ecommerce_db;
\q
```

**Option B: Using pgAdmin (GUI)**
1. Open pgAdmin 4
2. Connect to PostgreSQL server
3. Right-click "Databases" → "Create" → "Database"
4. Name: `ecommerce_db`, Owner: `postgres`
5. Click "Save"

**See `MANUAL_DATABASE_SETUP.md` for detailed instructions.**

### Step 2: Set Database Password (if different from default)

If your PostgreSQL password is NOT `postgres`, set it:
```powershell
$env:DB_PASSWORD = "your_actual_password"
```

### Step 3: Run the Backend

**Option A: Using the run script**
```powershell
cd backend
.\run-backend.ps1
```

**Option B: Using Maven directly**
```powershell
cd backend
mvn spring-boot:run
```

**Option C: Build and run JAR**
```powershell
cd backend
mvn clean package
java -jar target/bag-mop-platform-1.0.0.jar
```

### Step 4: Verify Backend is Running

Once started, you should see:
- ✅ Application started successfully
- ✅ Flyway migrations executed
- ✅ Server running on port 8080

Access points:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/actuator/health

## 🔧 Configuration

### Database Connection

Default settings (in `application.yml`):
- **Host**: `localhost`
- **Port**: `5432`
- **Database**: `ecommerce_db`
- **Username**: `postgres`
- **Password**: `postgres` (or set via `DB_PASSWORD` env var)

### Environment Variables

You can override defaults using environment variables:
```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5432/ecommerce_db"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "your_password"
$env:JWT_SECRET = "your-secret-key-min-32-chars"
$env:SERVER_PORT = "8080"
```

## 📋 What Happens on First Run

1. **Database Connection**: Connects to PostgreSQL
2. **Flyway Migrations**: Automatically creates all tables
   - `V1__initial_schema.sql` - Creates all tables
   - `V2__seed_data.sql` - Inserts initial data (categories, admin user)
3. **Application Start**: Spring Boot starts the server

## 👤 Default Admin User

After first run, you can login with:
- **Email**: `admin@example.com`
- **Password**: `admin123`

**⚠️ IMPORTANT**: Change this password in production!

## 🐛 Troubleshooting

### Database Connection Error
```
Connection refused or authentication failed
```
**Solution**: 
1. Verify PostgreSQL is running: `Get-Service -Name "*postgres*"`
2. Check database exists: `psql -U postgres -l`
3. Verify password: Set `$env:DB_PASSWORD` correctly

### Port Already in Use
```
Port 8080 is already in use
```
**Solution**: 
1. Change port: `$env:SERVER_PORT = "8081"`
2. Or stop the process using port 8080

### Compilation Errors
**Solution**: 
- Run `mvn clean compile` to see detailed errors
- All Lombok issues have been fixed ✅

## 📚 Additional Resources

- **Database Setup**: See `MANUAL_DATABASE_SETUP.md`
- **Full Documentation**: See `README.md`
- **Project Overview**: See `../PROJECT_README.md`

## ✅ Next Steps

1. ✅ Prerequisites checked
2. ✅ Code compilation fixed
3. ⏳ Create database (manual step - see Step 1)
4. ⏳ Run backend
5. ⏳ Test API endpoints

---

**Ready to start?** Follow Step 1 above to create the database, then run the backend!

