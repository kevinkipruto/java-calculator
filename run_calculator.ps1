Write-Host "Java Calculator Program"
Write-Host "========================"
Write-Host ""
Write-Host "This PowerShell script helps run the Java Calculator program."
Write-Host ""
Write-Host "Options:"
Write-Host "  1. Run the interactive calculator (App.java)"
Write-Host "  2. Run the test program (TestCalculator.java)"
Write-Host "  3. Compile all Java files"
Write-Host "  4. Exit"
Write-Host ""

$choice = Read-Host "Enter your choice (1-4)"

switch ($choice) {
    "1" {
        Write-Host ""
        Write-Host "Running interactive calculator..."
        Write-Host "================================="
        if (Test-Path "bin\App.class") {
            java -cp bin App
        } else {
            Write-Host "Compiling first..."
            javac -d bin src\App.java src\Calculator.java
            if ($LASTEXITCODE -eq 0) {
                java -cp bin App
            } else {
                Write-Host "Compilation failed. Please check Java installation."
            }
        }
    }
    "2" {
        Write-Host ""
        Write-Host "Running test program..."
        Write-Host "========================"
        if (Test-Path "bin\TestCalculator.class") {
            java -cp bin TestCalculator
        } else {
            Write-Host "Compiling first..."
            javac -d bin src\Calculator.java TestCalculator.java
            if ($LASTEXITCODE -eq 0) {
                java -cp bin TestCalculator
            } else {
                Write-Host "Compilation failed. Please check Java installation."
            }
        }
    }
    "3" {
        Write-Host ""
        Write-Host "Compiling all Java files..."
        Write-Host "==========================="
        javac -d bin src\*.java TestCalculator.java
        if ($LASTEXITCODE -eq 0) {
            Write-Host "Compilation successful!"
        } else {
            Write-Host "Compilation failed. Please check Java installation."
        }
    }
    "4" {
        Write-Host "Exiting..."
        exit 0
    }
    default {
        Write-Host "Invalid choice. Please run the script again."
    }
}

Write-Host ""
Read-Host "Press Enter to continue..."