# ===============================
# Start All Microservices Script
# ===============================

Clear-Host

Write-Host "=====================================" -ForegroundColor Cyan
Write-Host " Student Grade Management System" -ForegroundColor Cyan
Write-Host " Microservices Startup Script" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""

# -------------------------------
# JAVA_HOME
# -------------------------------
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"

# -------------------------------
# Check Java
# -------------------------------
Write-Host "[1/5] Checking Java..." -ForegroundColor Yellow
try {
    java -version | Out-Null
    Write-Host "Java OK (JDK 17)" -ForegroundColor Green
} catch {
    Write-Host "Java not found" -ForegroundColor Red
    exit 1
}

# -------------------------------
# Start Nacos
# -------------------------------
Write-Host ""
Write-Host "[2/5] Starting Nacos..." -ForegroundColor Yellow

$nacosDir = Join-Path $PSScriptRoot "nacos-2.3.2\nacos"

Start-Process powershell `
    -WorkingDirectory $nacosDir `
    -ArgumentList "-NoExit", "-Command", "bin\startup.cmd -m standalone"

Start-Sleep -Seconds 30

try {
    Invoke-WebRequest "http://localhost:8848/nacos" -TimeoutSec 5 | Out-Null
    Write-Host "Nacos OK" -ForegroundColor Green
} catch {
    Write-Host "Nacos failed" -ForegroundColor Red
    exit 1
}

# -------------------------------
# Services
# -------------------------------
Write-Host ""
Write-Host "[3/5] Starting services..." -ForegroundColor Yellow

$services = @(
    @{ Name="user-service";       Port=8080; Desc="User Service" },
    @{ Name="course-service";     Port=8081; Desc="Course Service" },
    @{ Name="enrollment-service"; Port=8082; Desc="Enrollment Service" },
    @{ Name="grade-service";      Port=8083; Desc="Grade Service" }
)

foreach ($s in $services) {

    $serviceDir = Join-Path $PSScriptRoot $s.Name

    Write-Host "Building $($s.Desc)..." -ForegroundColor Gray
    Push-Location $serviceDir
    mvn clean package -DskipTests
    Pop-Location

    Write-Host "Starting $($s.Desc)..." -ForegroundColor Gray
    Start-Process powershell `
        -WorkingDirectory $serviceDir `
        -ArgumentList "-NoExit", "-Command", "java -jar target\$($s.Name)-0.0.1-SNAPSHOT.jar"

    Start-Sleep -Seconds 3
}

# -------------------------------
# Health Check
# -------------------------------
Write-Host ""
Write-Host "[4/5] Checking health..." -ForegroundColor Yellow

$allHealthy = $true

foreach ($s in $services) {
    try {
        Invoke-WebRequest "http://localhost:$($s.Port)/actuator/health" -TimeoutSec 3 | Out-Null
        Write-Host "$($s.Desc) OK" -ForegroundColor Green
    } catch {
        Write-Host "$($s.Desc) FAILED" -ForegroundColor Red
        $allHealthy = $false
    }
}

# -------------------------------
# Summary
# -------------------------------
Write-Host ""
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host " Startup Finished" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

Write-Host ""
Write-Host "Nacos: http://localhost:8848/nacos"
Write-Host "User:  http://localhost:8080"
Write-Host "Course:http://localhost:8081"
Write-Host "Enroll:http://localhost:8082"
Write-Host "Grade: http://localhost:8083"

Write-Host ""
Write-Host "Hint: run .\test-api.ps1" -ForegroundColor Cyan

if ($allHealthy) {
    Write-Host "ALL SERVICES OK" -ForegroundColor Green
} else {
    Write-Host "SOME SERVICES FAILED" -ForegroundColor Yellow
}
