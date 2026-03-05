# Java Calculator Program

A comprehensive Java calculator application with a user-friendly command-line interface.

## Features

- **Basic Arithmetic Operations**: Addition, subtraction, multiplication, division
- **Advanced Operations**: Modulo, power, square root, absolute value
- **Error Handling**: Division by zero protection, negative square root validation
- **Input Validation**: Robust number parsing with error messages
- **User-Friendly Interface**: Menu-driven interface with clear prompts
- **Formatted Output**: Results displayed with 2 decimal places

## Project Structure

```
src/
├── App.java              # Main application with user interface
└── Calculator.java       # Calculator logic and operations

TestCalculator.java      # Test program to verify calculator functionality
README.md               # This documentation
.vscode/settings.json   # VS Code Java configuration
```

## How to Run

### Using VS Code:
1. Open the project in VS Code
2. Open `src/App.java`
3. Click the "Run" button above the main method
4. Or use `F5` to debug/run

### Using Test Program:
1. Open `TestCalculator.java`
2. Click the "Run" button above the main method
3. This will run all calculator operations with sample data

## Calculator Operations

The calculator supports the following operations:

1. **Addition (+)**: Add two numbers
2. **Subtraction (-)**: Subtract second number from first
3. **Multiplication (×)**: Multiply two numbers
4. **Division (÷)**: Divide first number by second (with zero check)
5. **Modulo (%)**: Calculate remainder of division
6. **Power (x^y)**: Raise base to exponent power
7. **Square Root (√)**: Calculate square root (non-negative only)
8. **Absolute Value (|x|)**: Get absolute value of a number

## Code Structure

### Calculator.java
Contains the core calculator logic with the following methods:
- `add(double a, double b)`
- `subtract(double a, double b)`
- `multiply(double a, double b)`
- `divide(double a, double b)` - throws `ArithmeticException` for division by zero
- `modulo(double a, double b)` - throws `ArithmeticException` for zero divisor
- `power(double base, double exponent)`
- `squareRoot(double a)` - throws `IllegalArgumentException` for negative numbers
- `absolute(double a)`

### App.java
Provides the user interface with:
- Menu-driven navigation
- Input validation and error handling
- Formatted output display
- Continuous operation until user chooses to exit

## Example Usage

When you run the program, you'll see:

```
        JAVA CALCULATOR PROGRAM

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

Enter your choice (1-9): 1

--- ADDITION ---
Enter first number: 5.5
Enter second number: 3.2
5.50 + 3.20 = 8.70
```

## Testing

The `TestCalculator.java` file provides comprehensive testing of all calculator operations including edge cases like division by zero and negative square roots.

## Requirements

- Java Development Kit (JDK) 8 or higher
- VS Code with Java Extension Pack (recommended)

## VS Code Configuration

The project is pre-configured for VS Code with:
- Source path: `src`
- Output path: `bin`
- Library path: `lib/**/*.jar`

## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
