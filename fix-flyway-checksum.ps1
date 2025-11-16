# Fix Flyway Checksum Mismatch
# This script repairs Flyway's schema history after modifying a migration file

Write-Host "=== Flyway Checksum Repair ===" -ForegroundColor Cyan
Write-Host ""
Write-Host "This script will repair Flyway's checksum for the modified migration." -ForegroundColor Yellow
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
Write-Host "Repairing Flyway checksum..." -ForegroundColor Cyan

# Repair Flyway checksum for version 1
# The new checksum is 110926115 (from the error message)
$result = & $pgPath -U postgres -h localhost -d ecommerce_db -c "UPDATE flyway_schema_history SET checksum = 110926115 WHERE version = '1';" 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "Flyway checksum repaired successfully!" -ForegroundColor Green
    Write-Host ""
    Write-Host "You can now run the application: mvn spring-boot:run" -ForegroundColor Cyan
} else {
    Write-Host "ERROR: Failed to repair checksum" -ForegroundColor Red
    Write-Host $result -ForegroundColor Red
    Write-Host ""
    Write-Host "Alternative: Drop and recreate the database" -ForegroundColor Yellow
}

# Clear password
Remove-Item Env:\PGPASSWORD

