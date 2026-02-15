@echo off
set "JAVA_HOME=C:\Program Files\Java\jdk-25.0.2"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling...
if not exist "bin" mkdir bin
javac -d bin hospital/*.java HospitalGUI.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Running GUI...
start javaw -cp bin HospitalGUI
