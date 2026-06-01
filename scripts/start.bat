@echo off
REM ──────────────────────────────────────────────────────────
REM   Запуск Tomcat и открытие приложения в браузере
REM ──────────────────────────────────────────────────────────
title Учёт скидочных акций :: Start

set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot"
set "CATALINA_HOME=D:\dev\apache-tomcat-10.0.27"
set "APP_URL=http://localhost:8080/discounts/"

REM проверяем, не занят ли порт 8080
netstat -ano | findstr ":8080 " >nul && (
    echo [INFO] Tomcat is already listening on 8080.
    goto :open
)

echo [INFO] Starting Tomcat...
start "" /B "%CATALINA_HOME%\bin\startup.bat"
timeout /t 6 /nobreak >nul

:open
echo [INFO] Launching %APP_URL%
start "" "%APP_URL%"

echo.
echo Done. (stop.bat - shutdown, deploy.bat - rebuild)
timeout /t 3 /nobreak >nul
