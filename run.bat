@echo off
chcp 65001 >nul
cd /d "%~dp0"

if not exist bin mkdir bin
javac -encoding UTF-8 -d bin src\*.java
if errorlevel 1 (
    echo Bien dich bi loi!
    pause
    exit /b
)

java -Dfile.encoding=UTF-8 -cp bin Main
pause
