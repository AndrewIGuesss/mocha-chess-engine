@echo off
cd /d "%~dp0"
set JDK=C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin
echo building mocha...
if exist out rmdir /s /q out
dir /s /b src\*.java > sources.txt
"%JDK%\javac.exe" -d out @sources.txt
if errorlevel 1 goto fail
"%JDK%\jar.exe" cfe mocha.jar uci.Main -C out .
echo done
goto end
:fail
echo build failed
:end
pause
