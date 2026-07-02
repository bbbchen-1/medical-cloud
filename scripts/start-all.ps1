# medical-cloud 一键启动脚本（Windows）
$ErrorActionPreference = 'Stop'
$ProjectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$Mvn = 'C:\Users\陈大为\tools\apache-maven-3.9.6\bin\mvn.cmd'
$env:JAVA_HOME = 'D:\java\jdk-17.0.14'

function Start-Infra {
    if (-not (Test-NetConnection 127.0.0.1 -Port 6379 -WarningAction SilentlyContinue).TcpTestSucceeded) {
        Start-Process -FilePath 'C:\Users\陈大为\tools\redis\redis-server.exe' `
            -ArgumentList 'C:\Users\陈大为\tools\redis\redis.windows.conf' -WindowStyle Hidden
        Write-Host 'Redis started'
    }
    if (-not (Test-NetConnection 127.0.0.1 -Port 8848 -WarningAction SilentlyContinue).TcpTestSucceeded) {
        $env:JAVA_HOME = 'D:\java\jdk-17.0.14'
        Start-Process cmd -ArgumentList '/c', 'C:\Users\陈大为\tools\nacos\bin\startup.cmd -m standalone' -WindowStyle Minimized
        Write-Host 'Nacos starting...'
        Start-Sleep -Seconds 15
    }
}

function Start-ServiceModule([string]$Module) {
    Start-Process powershell -ArgumentList @(
        '-NoExit', '-Command',
        "`$env:JAVA_HOME='D:\java\jdk-17.0.14'; & '$Mvn' -f '$ProjectRoot\pom.xml' spring-boot:run -pl $Module -DskipTests"
    ) -WindowStyle Minimized
    Write-Host "Starting $Module ..."
    Start-Sleep -Seconds 8
}

Start-Infra

$modules = @(
    'medical-auth',
    'medical-patient',
    'medical-doctor',
    'medical-pharmacy',
    'medical-appointment',
    'medical-record',
    'medical-gateway'
)

foreach ($m in $modules) { Start-ServiceModule $m }

Write-Host ''
Write-Host 'All services starting. Open http://localhost:8080/doc.html'
Write-Host 'Login: admin / 123456'
