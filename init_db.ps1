# PowerShell script to initialize the SQLite database

$dbPath = "src\main\webapp\WEB-INF\database\library.db"
$sqlScript = "database\init_database.sql"

Write-Host "Initializing Library Management System Database..." -ForegroundColor Green

# Check if SQLite is available
$sqliteExists = Get-Command sqlite3 -ErrorAction SilentlyContinue

if ($sqliteExists) {
    Write-Host "Using sqlite3 to create database..." -ForegroundColor Yellow
    
    # Remove existing database if present
    if (Test-Path $dbPath) {
        Remove-Item $dbPath -Force
        Write-Host "Removed existing database" -ForegroundColor Yellow
    }
    
    # Create database using sqlite3
    Get-Content $sqlScript | sqlite3 $dbPath
    Write-Host "Database created successfully at: $dbPath" -ForegroundColor Green
} else {
    Write-Host "SQLite command-line tool not found. Creating database manually..." -ForegroundColor Yellow
    
    # Create a simple initialization using .NET SQLite if available
    # For now, just create the file and let the application initialize it
    if (!(Test-Path $dbPath)) {
        New-Item -Path $dbPath -ItemType File -Force | Out-Null
        Write-Host "Created empty database file at: $dbPath" -ForegroundColor Green
        Write-Host "Database tables will be created automatically when the application starts." -ForegroundColor Cyan
    }
}

Write-Host "`nDatabase setup complete!" -ForegroundColor Green
Write-Host "You can now run the application." -ForegroundColor Cyan
