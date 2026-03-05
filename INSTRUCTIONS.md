# Java Calculator Program - Instructions

## Quick Start

### Option 1: Using VS Code (Recommended)
1. Open the project folder in VS Code
2. Open `src/App.java`
3. Click the "Run" button above the `main` method
4. Or press `F5` to run in debug mode

### Option 2: Using Test Program
1. Open `TestCalculator.java`
2. Click the "Run" button above the `main` method
3. This will run all calculator operations with sample data

### Option 3: Using Command Line (if Java is installed)
1. Open Command Prompt or PowerShell in this directory
2. Run the batch file: `run_calculator.bat`
3. Or run the PowerShell script: `.\run_calculator.ps1`

## Files Created

1. **`src/Calculator.java`** - Core calculator logic with all mathematical operations
2. **`src/App.java`** - Main application with user interface
3. **`TestCalculator.java`** - Test program to verify all operations
4. **`run_calculator.bat`** - Batch file for easy execution
5. **`run_calculator.ps1`** - PowerShell script for easy execution
6. **`README.md`** - Updated documentation
7. **`INSTRUCTIONS.md`** - This file

## Calculator Features

The calculator includes:

### Basic Operations:
- Addition (+)
- Subtraction (-)
- Multiplication (×)
- Division (÷) with zero-division protection

### Advanced Operations:
- Modulo (%) with zero-division protection
- Power (x^y)
- Square Root (√) with negative number validation
- Absolute Value (|x|)

### User Interface Features:
- Menu-driven navigation
- Input validation with helpful error messages
- Formatted output (2 decimal places)
- Continuous operation until exit
- Clear prompts and instructions

## Testing

The `TestCalculator.java` file tests all operations including edge cases:
- Normal arithmetic operations
- Division by zero (properly handled)
- Square root of negative numbers (properly handled)
- Various number types (integers, decimals, negative numbers)

## Code Structure

### Calculator Class (`Calculator.java`)
Contains pure mathematical operations with proper error handling:
- Each method has JavaDoc comments
- Input validation for division and square root
- Uses standard Java math library

### App Class (`App.java`)
Provides the user interface:
- Scanner for user input
- Menu system with switch statement
- Input validation loops
- Formatted output using `printf`
- Clean separation of concerns

## Running the Program

When you run `App.java`, you'll see:

```
========================================
        JAVA CALCULATOR PROGRAM
========================================

--- CALCULATOR MENU ---
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Modulo (%)
6. Power (x^y)
7. Square Root (√)
8. Absolute Value (|x|)
9. Exit

Enter your choice (1-9): 
```

## Example Session

```
Enter your choice (1-9): 1

--- ADDITION ---
Enter first number: 12.5
Enter second number: 7.3
12.50 + 7.30 = 19.80

Press Enter to continue...
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- VS Code with Java Extension Pack (recommended for easiest use)

## Troubleshooting

If you get "javac is not recognized" error:
1. Make sure Java is installed: Open Command Prompt and type `java -version`
2. If not installed, download from https://adoptium.net/
3. Add Java to your PATH environment variable

## VS Code Tips

1. The project is pre-configured in `.vscode/settings.json`
2. Source files are in `src/` folder
3. Compiled classes will go to `bin/` folder
4. You can use the "Run and Debug" panel on the left sidebar

## Extending the Calculator

To add more operations:
1. Add new methods to `Calculator.java`
2. Add menu options in `App.java`
3. Create corresponding `performOperation()` methods
4. Update the switch statement in the main menu

Enjoy your Java Calculator Program!