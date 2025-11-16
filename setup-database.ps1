# Database Setup Script for E-Commerce Platform
# This script creates the ecommerce_db database in PostgreSQL

Write-Host "=== E-Commerce Platform - Database Setup ===" -ForegroundColor Cyan
Write-Host ""

# Check if PostgreSQL is installed
$pgPath = "C:\Program Files\PostgreSQL\17\bin\psql.exe"
if (-not (Test-Path $pgPath)) {
    $pgPath = "C:\Program Files\PostgreSQL\13\bin\psql.exe"
    if (-not (Test-Path $pgPath)) {
        Write-Host "ERROR: PostgreSQL not found!" -ForegroundColor Red
        exit 1
    }
}

Write-Host "Found PostgreSQL at: $pgPath" -ForegroundColor Green
Write-Host ""

# Prompt for PostgreSQL password
$pgPassword = Read-Host "Enter PostgreSQL password for user 'postgres' (or press Enter to skip)" -AsSecureString
$BSTR = [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($pgPassword)
$plainPassword = [System.Runtime.InteropServices.Marshal]::PtrToStringAuto($BSTR)

if ([string]::IsNullOrEmpty($plainPassword)) {
    Write-Host "Skipping database creation. You can create it manually:" -ForegroundColor Yellow
    Write-Host "  psql -U postgres -c 'CREATE DATABASE ecommerce_db;'" -ForegroundColor Yellow
    exit 0
}

# Set password environment variable
$env:PGPASSWORD = $plainPassword

# Check if database exists
Write-Host "Checking if database 'ecommerce_db' exists..." -ForegroundColor Cyan
$dbExists = & $pgPath -U postgres -h localhost -tAc "SELECT 1 FROM pg_database WHERE datname='ecommerce_db'" 2>&1

if ($dbExists -eq "1") {
    Write-Host "Database 'ecommerce_db' already exists!" -ForegroundColor Green
} else {
    Write-Host "Creating database 'ecommerce_db'..." -ForegroundColor Cyan
    $result = & $pgPath -U postgres -h localhost -c "CREATE DATABASE ecommerce_db;" 2>&1
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Database 'ecommerce_db' created successfully!" -ForegroundColor Green
    } else {
        Write-Host "ERROR: Failed to create database" -ForegroundColor Red
        Write-Host $result -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host "=== Database Setup Complete ===" -ForegroundColor Green
Write-Host "You can now run the backend with: mvn spring-boot:run" -ForegroundColor Cyan

# Clear password from environment
Remove-Item Env:\PGPASSWORD

