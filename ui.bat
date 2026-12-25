@echo off
setlocal
rem CPI Groovy Tester - Weboberflaeche auf http://localhost:8899
cd /d "%~dp0"

where java >nul 2>nul
if errorlevel 1 (
    echo Java was not found. Install JDK 17 or newer and make sure it is
    echo in your PATH ^(for example Eclipse Temurin,
    echo https://adoptium.net^).
    exit /b 2
)

set "JAR=target\cpi-groovy-tester.jar"
if not exist "%JAR%" (
    echo JAR missing - build it first with build.bat
    exit /b 2
)
java @jvm.options -jar "%JAR%" ui %*
exit /b %ERRORLEVEL%
