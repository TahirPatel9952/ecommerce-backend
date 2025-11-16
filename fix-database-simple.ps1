# Simple Database Fix Script
# Drops and recreates the database to fix Flyway checksum issues

Write-Host "=== Database Fix Script ===" -ForegroundColor Cyan
Write-Host ""

# Check if PostgreSQL is available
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
$pgPassword = Read-Host "Enter PostgreSQL password for user 'postgres'" -AsSecureString
$BSTR = [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($pgPassword)
$plainPassword = [System.Runtime.InteropServices.Marshal]::PtrToStringAuto($BSTR)

$env:PGPASSWORD = $plainPassword

Write-Host ""
Write-Host "Dropping and recreating database..." -ForegroundColor Cyan

# Disconnect all connections to the database first
Write-Host "Disconnecting existing connections..." -ForegroundColor Yellow
& $pgPath -U postgres -h localhost -c "SELECT pg_terminate_backend(pid) FROM pg_stat_activity WHERE datname = 'ecommerce_db' AND pid <> pg_backend_pid();" 2>&1 | Out-Null

# Drop database
Write-Host "Dropping database..." -ForegroundColor Yellow
$dropResult = & $pgPath -U postgres -h localhost -c "DROP DATABASE IF EXISTS ecommerce_db;" 2>&1

if ($LASTEXITCODE -ne 0 -and $dropResult -notmatch "does not exist") {
    Write-Host "Warning: $dropResult" -ForegroundColor Yellow
}

# Create database
Write-Host "Creating database..." -ForegroundColor Yellow
$createResult = & $pgPath -U postgres -h localhost -c "CREATE DATABASE ecommerce_db;" 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "✓ Database recreated successfully!" -ForegroundColor Green
    Write-Host ""
    Write-Host "You can now run the application:" -ForegroundColor Cyan
    Write-Host "  cd backend" -ForegroundColor White
    Write-Host "  mvn spring-boot:run" -ForegroundColor White
} else {
    Write-Host ""
    Write-Host "ERROR: Failed to create database" -ForegroundColor Red
    Write-Host $createResult -ForegroundColor Red
    Write-Host ""
    Write-Host "Try running manually:" -ForegroundColor Yellow
    Write-Host "  cd 'C:\Program Files\PostgreSQL\17\bin'" -ForegroundColor White
    Write-Host "  .\psql.exe -U postgres" -ForegroundColor White
    Write-Host "  DROP DATABASE ecommerce_db;" -ForegroundColor White
    Write-Host "  CREATE DATABASE ecommerce_db;" -ForegroundColor White
    Write-Host "  \q" -ForegroundColor White
}

# Clear password
Remove-Item Env:\PGPASSWORD

Write-Host ""

