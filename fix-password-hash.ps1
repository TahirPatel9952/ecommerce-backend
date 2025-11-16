# Fix Password Hash for Test Users
# This script helps you generate and update password hashes

Write-Host "Password Hash Fix Utility" -ForegroundColor Cyan
Write-Host "=========================" -ForegroundColor Cyan
Write-Host ""

# Option 1: Generate hash using Java
Write-Host "Option 1: Generate new hash using Java" -ForegroundColor Yellow
Write-Host "Run this command to generate a fresh BCrypt hash:" -ForegroundColor White
Write-Host "  mvn exec:java -Dexec.mainClass=`"com.ecommerce.util.PasswordHashGenerator`"" -ForegroundColor Green
Write-Host ""

# Option 2: Use pre-generated hash
Write-Host "Option 2: Use pre-generated hash (for password: password123)" -ForegroundColor Yellow
Write-Host "Hash: `$2a`$10`$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy" -ForegroundColor White
Write-Host ""

# Option 3: Run SQL directly
Write-Host "Option 3: Run SQL script" -ForegroundColor Yellow
Write-Host "Run this SQL in your PostgreSQL database:" -ForegroundColor White
Write-Host "  psql -U postgres -d ecommerce_db -f fix-password-hash.sql" -ForegroundColor Green
Write-Host ""

# Or use psql with inline command
Write-Host "Or run this inline SQL command:" -ForegroundColor Yellow
$sqlCommand = @"
UPDATE users SET password_hash = '`$2a`$10`$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy' WHERE email = 'admin@example.com';
"@
Write-Host $sqlCommand -ForegroundColor White
Write-Host ""

Write-Host "After updating, test login with:" -ForegroundColor Cyan
Write-Host "  Email: admin@example.com" -ForegroundColor White
Write-Host "  Password: password123" -ForegroundColor White

