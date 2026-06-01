@echo off
setlocal
REM ──────────────────────────────────────────────────────────
REM   Полное развёртывание с нуля: БД + сборка + Tomcat
REM ──────────────────────────────────────────────────────────
title Учёт скидочных акций :: Clone-and-run

set "PG_BIN=C:\Program Files\PostgreSQL\16\bin"
set "PROJECT=%~dp0.."
set "JAVA_SRC=%PROJECT%\src\main\java"
set PGPASSWORD=postgres

echo [STEP 1/4] (re)creating database discounts_jee...
"%PG_BIN%\psql.exe" -U postgres -h localhost -c "DROP DATABASE IF EXISTS discounts_jee;"
"%PG_BIN%\psql.exe" -U postgres -h localhost -c "CREATE DATABASE discounts_jee;"

echo [STEP 2/4] applying init_db.sql...
"%PG_BIN%\psql.exe" -U postgres -h localhost -d discounts_jee -f "%JAVA_SRC%\config\init_db.sql"

echo [STEP 3/4] build and deploy...
call "%~dp0deploy.bat"

echo [STEP 4/4] start Tomcat...
call "%~dp0start.bat"
endlocal
