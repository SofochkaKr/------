@echo off
setlocal EnableDelayedExpansion
REM ──────────────────────────────────────────────────────────
REM   Сборка проекта и развёртывание в Tomcat
REM ──────────────────────────────────────────────────────────
title Учёт скидочных акций :: Deploy

set "TOMCAT_HOME=D:\dev\apache-tomcat-10.0.27"
set "WEBAPPS=%TOMCAT_HOME%\webapps"
set "PROJECT=%~dp0.."
set "WEBAPP_SRC=%PROJECT%\src\main\webapp"
set "JAVA_SRC=%PROJECT%\src\main\java"
set "BUILD=%PROJECT%\build\classes"
set "JAVAC=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot\bin\javac.exe"
set "CP=%TOMCAT_HOME%\lib\*;%WEBAPP_SRC%\WEB-INF\lib\*"

REM ---- 1. Чистая сборка
if exist "%BUILD%" rmdir /S /Q "%BUILD%"
mkdir "%BUILD%"

echo [STEP 1/3] Compiling sources (UTF-8)...
set "SRC_LIST="
for /r "%JAVA_SRC%" %%f in (*.java) do set "SRC_LIST=!SRC_LIST! "%%f""
"%JAVAC%" -encoding UTF-8 -d "%BUILD%" -cp "%CP%" !SRC_LIST!
if errorlevel 1 (
    echo [ERROR] Build failed.
    exit /b 1
)

REM ---- 2. Очистка предыдущего deploy
echo [STEP 2/3] Cleaning previous deploy...
if exist "%WEBAPPS%\discounts" rmdir /S /Q "%WEBAPPS%\discounts"

REM ---- 3. Копирование webapp и classes
echo [STEP 3/3] Copying webapp to Tomcat...
xcopy "%WEBAPP_SRC%" "%WEBAPPS%\discounts\" /E /I /Y /Q
if not exist "%WEBAPPS%\discounts\WEB-INF\classes" mkdir "%WEBAPPS%\discounts\WEB-INF\classes"
xcopy "%BUILD%" "%WEBAPPS%\discounts\WEB-INF\classes\" /E /I /Y /Q

REM Properties-файл должен быть в classpath
if exist "%JAVA_SRC%\config\config.properties" (
    if not exist "%WEBAPPS%\discounts\WEB-INF\classes\config" mkdir "%WEBAPPS%\discounts\WEB-INF\classes\config"
    copy /Y "%JAVA_SRC%\config\config.properties" "%WEBAPPS%\discounts\WEB-INF\classes\config\" >nul
)

echo.
echo [DONE] Deploy completed. Restart Tomcat to apply Java changes.
timeout /t 3 /nobreak >nul
endlocal
