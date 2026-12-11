@echo off
title Daily Expense Tracker
echo ========================================
echo         DAILY EXPENSE TRACKER
echo ========================================
echo.

where java >nul 2>nul
if %ERRORLEVEL% equ 0 (
    if not exist "bin\Main.class" (
        echo Compiling source files first...
        call compile.bat
    )
    java -cp bin Main
) else (
    echo [NOTE] 'java' is not recognized on your system.
    echo Please install Java or add it to PATH to run from batch file.
)
echo.
pause
