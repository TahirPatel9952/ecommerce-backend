# Quick Fix for Flyway Checksum Error
# This script provides the fastest solution

Write-Host "=== Quick Fix for Flyway Checksum Error ===" -ForegroundColor Cyan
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
Write-Host "Choose an option:" -ForegroundColor Yellow
Write-Host "1. Drop and recreate database (Recommended - cleanest)" -ForegroundColor White
Write-Host "2. Repair Flyway checksum (Quick fix)" -ForegroundColor White
Write-Host ""
$choice = Read-Host "Enter choice (1 or 2)"

if ($choice -eq "1") {
    Write-Host ""
    Write-Host "Dropping and recreating database..." -ForegroundColor Cyan
    
    # Drop database (need to disconnect first)
    & $pgPath -U postgres -h localhost -c "SELECT pg_terminate_backend(pid) FROM pg_stat_activity WHERE datname = 'ecommerce_db' AND pid <> pg_backend_pid();" 2>&1 | Out-Null
    & $pgPath -U postgres -h localhost -c "DROP DATABASE IF EXISTS ecommerce_db;" 2>&1 | Out-Null
    
    # Create database
    $result = & $pgPath -U postgres -h localhost -c "CREATE DATABASE ecommerce_db;" 2>&1
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Database recreated successfully!" -ForegroundColor Green
    } else {
        Write-Host "ERROR: Failed to recreate database" -ForegroundColor Red
        Write-Host $result -ForegroundColor Red
    }
} elseif ($choice -eq "2") {
    Write-Host ""
    Write-Host "Repairing Flyway checksum..." -ForegroundColor Cyan
    
    # Repair checksum
    $result = & $pgPath -U postgres -h localhost -d ecommerce_db -c "UPDATE flyway_schema_history SET checksum = 110926115 WHERE version = '1';" 2>&1
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Checksum repaired successfully!" -ForegroundColor Green
    } else {
        Write-Host "ERROR: Failed to repair checksum" -ForegroundColor Red
        Write-Host $result -ForegroundColor Red
    }
} else {
    Write-Host "Invalid choice!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "=== Fix Complete ===" -ForegroundColor Green
Write-Host "You can now run: mvn spring-boot:run" -ForegroundColor Cyan

# Clear password
Remove-Item Env:\PGPASSWORD

