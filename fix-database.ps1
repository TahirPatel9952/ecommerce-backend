# Fix Database Script
# This script helps fix the missing updated_at column in audit_logs table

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
Write-Host "Checking if audit_logs table exists..." -ForegroundColor Cyan

# Check if table exists
$tableExists = & $pgPath -U postgres -h localhost -d ecommerce_db -tAc "SELECT 1 FROM information_schema.tables WHERE table_name='audit_logs';" 2>&1

if ($tableExists -eq "1") {
    Write-Host "Table 'audit_logs' exists. Checking for updated_at column..." -ForegroundColor Yellow
    
    # Check if column exists
    $columnExists = & $pgPath -U postgres -h localhost -d ecommerce_db -tAc "SELECT 1 FROM information_schema.columns WHERE table_name='audit_logs' AND column_name='updated_at';" 2>&1
    
    if ($columnExists -eq "1") {
        Write-Host "Column 'updated_at' already exists!" -ForegroundColor Green
    } else {
        Write-Host "Adding missing 'updated_at' column..." -ForegroundColor Cyan
        $result = & $pgPath -U postgres -h localhost -d ecommerce_db -c "ALTER TABLE audit_logs ADD COLUMN updated_at TIMESTAMP;" 2>&1
        
        if ($LASTEXITCODE -eq 0) {
            Write-Host "Column 'updated_at' added successfully!" -ForegroundColor Green
        } else {
            Write-Host "ERROR: Failed to add column" -ForegroundColor Red
            Write-Host $result -ForegroundColor Red
        }
    }
} else {
    Write-Host "Table 'audit_logs' does not exist yet. It will be created when you run the application." -ForegroundColor Yellow
}

Write-Host ""
Write-Host "=== Fix Complete ===" -ForegroundColor Green
Write-Host "You can now run the backend: mvn spring-boot:run" -ForegroundColor Cyan

# Clear password
Remove-Item Env:\PGPASSWORD

