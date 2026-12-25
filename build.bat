@echo off
setlocal
rem Baut das JAR. Zusaetzliche Argumente gehen an Maven durch, z.B.:
rem   build.bat -Pgroovy3
cd /d "%~dp0"

where java >nul 2>nul
if errorlevel 1 (
    echo Java was not found. Install JDK 17 or newer and make sure it is
    echo in your PATH ^(for example Eclipse Temurin,
    echo https://adoptium.net^).
    exit /b 2
)

where mvn >nul 2>nul
if errorlevel 1 (
    echo Maven ^(mvn^) was not found. Install Maven and make sure it is
    echo in your PATH: https://maven.apache.org/download.cgi
    echo Quick way with winget: winget install Apache.Maven
    echo Open a NEW terminal window after installing.
    exit /b 2
)

call mvn -q -B clean package %*
if errorlevel 1 exit /b %ERRORLEVEL%
echo Done: target\cpi-groovy-tester.jar
