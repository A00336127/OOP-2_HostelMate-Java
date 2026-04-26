@echo off
REM HostelMate plain Java runner - no Maven required
REM Requires JDK 25 installed and added to PATH

if not exist out mkdir out

javac --enable-preview --release 25 -d out ^
 src\com\hostelmate\model\*.java ^
 src\com\hostelmate\service\*.java ^
 src\com\hostelmate\util\*.java ^
 src\com\hostelmate\demo\*.java ^
 src\com\hostelmate\Main.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed.
    pause
    exit /b %ERRORLEVEL%
)

copy resources\*.properties out\ > nul

java --enable-preview -cp out com.hostelmate.Main
pause
