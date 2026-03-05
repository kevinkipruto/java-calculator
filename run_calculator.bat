@echo off
echo Java Calculator Program
echo ========================
echo.
echo This batch file helps run the Java Calculator program.
echo.
echo Options:
echo   1. Run the interactive calculator (App.java)
echo   2. Run the test program (TestCalculator.java)
echo   3. Compile all Java files
echo   4. Exit
echo.

set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" (
    echo.
    echo Running interactive calculator...
    echo =================================
    if exist bin\App.class (
        java -cp bin App
    ) else (
        echo Compiling first...
        javac -d bin src\App.java src\Calculator.java
        if errorlevel 1 (
            echo Compilation failed. Please check Java installation.
            pause
            exit /b 1
        )
        java -cp bin App
    )
) else if "%choice%"=="2" (
    echo.
    echo Running test program...
    echo ========================
    if exist bin\TestCalculator.class (
        java -cp bin TestCalculator
    ) else (
        echo Compiling first...
        javac -d bin src\Calculator.java TestCalculator.java
        if errorlevel 1 (
            echo Compilation failed. Please check Java installation.
            pause
            exit /b 1
        )
        java -cp bin TestCalculator
    )
) else if "%choice%"=="3" (
    echo.
    echo Compiling all Java files...
    echo ===========================
    javac -d bin src\*.java TestCalculator.java
    if errorlevel 1 (
        echo Compilation failed. Please check Java installation.
    ) else (
        echo Compilation successful!
    )
) else if "%choice%"=="4" (
    echo Exiting...
    exit /b 0
) else (
    echo Invalid choice. Please run the script again.
)

echo.
pause