@echo off
title Daily Expense Tracker - Compile
echo ========================================
echo       COMPILING DAILY EXPENSE TRACKER
echo ========================================
echo.

where javac >nul 2>nul
if %ERRORLEVEL% equ 0 (
    if not exist "bin" mkdir "bin"
    javac -d bin src\*.java
    if %ERRORLEVEL% equ 0 (
        echo [OK] Compilation successful!
        echo Files compiled into 'bin' folder.
        echo Run 'run.bat' to start the program.
    ) else (
        echo [ERROR] Compilation failed.
    )
) else (
    echo [NOTE] 'javac' is not recognized on your system.
    echo If Java is installed, make sure it is added to your PATH.
    echo Or you can copy src\*.java into any IDE (VS Code, Eclipse, IntelliJ, NetBeans) or Online Compiler!
)
echo.
pause
