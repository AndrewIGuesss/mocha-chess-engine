@echo off
rem needs a JDK 21 or newer on PATH; --release 21 makes the output run on Java 21+
cd /d "%~dp0"
echo building mocha...
if exist out rmdir /s /q out
dir /s /b src\*.java > sources.txt
javac --release 21 -d out @sources.txt
if errorlevel 1 goto fail
jar cfe mocha.jar uci.Main -C out .
if errorlevel 1 goto fail
echo done
goto end
:fail
echo build failed
:end
pause
