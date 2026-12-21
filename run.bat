@echo off
cd /d "%~dp0"
if not exist bin mkdir bin
javac -d bin -cp "lib/*" src\*.java
if errorlevel 1 (
    echo Kompilasi gagal.
    pause
    exit /b
)
java -cp "bin;lib/*" Main
