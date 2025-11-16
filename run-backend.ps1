# Run Backend Script for E-Commerce Platform
# This script runs the Spring Boot backend with proper configuration

Write-Host "=== E-Commerce Platform - Backend Startup ===" -ForegroundColor Cyan
Write-Host ""

# Navigate to backend directory
$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

# Check if database exists (optional check)
Write-Host "Checking prerequisites..." -ForegroundColor Cyan

# Check Java
$javaVersion = java -version 2>&1 | Select-String "version"
if ($javaVersion) {
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
} else {
    Write-Host "✗ Java not found!" -ForegroundColor Red
    exit 1
}

# Check Maven
$mavenVersion = mvn -version 2>&1 | Select-String "Apache Maven"
if ($mavenVersion) {
    Write-Host "✓ Maven found: $mavenVersion" -ForegroundColor Green
} else {
    Write-Host "✗ Maven not found!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "Starting Spring Boot application..." -ForegroundColor Cyan
Write-Host "Backend will be available at: http://localhost:8080" -ForegroundColor Yellow
Write-Host "Swagger UI will be available at: http://localhost:8080/swagger-ui.html" -ForegroundColor Yellow
Write-Host ""
Write-Host "Press Ctrl+C to stop the server" -ForegroundColor Gray
Write-Host ""

# Set environment variables (you can modify these)
if (-not $env:DB_PASSWORD) {
    Write-Host "Note: Using default DB_PASSWORD=postgres" -ForegroundColor Yellow
    Write-Host "      Set DB_PASSWORD environment variable if your password is different:" -ForegroundColor Yellow
    Write-Host "      `$env:DB_PASSWORD = 'your_password'" -ForegroundColor Yellow
    Write-Host ""
}

# Check if database exists (informational)
Write-Host "Make sure you have:" -ForegroundColor Cyan
Write-Host "  1. Created the database 'ecommerce_db' in PostgreSQL" -ForegroundColor White
Write-Host "  2. Set DB_PASSWORD if your password is not 'postgres'" -ForegroundColor White
Write-Host ""
Write-Host "See MANUAL_DATABASE_SETUP.md for database setup instructions" -ForegroundColor Gray
Write-Host ""

# Run Maven
mvn spring-boot:run

