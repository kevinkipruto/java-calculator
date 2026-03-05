import java.util.Scanner;

/**
 * Main application class for the Java Calculator Program.
 * Provides a command-line interface for performing arithmetic operations.
 */
public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Calculator calculator = new Calculator();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("        JAVA CALCULATOR PROGRAM");
        System.out.println("========================================");
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print("\nEnter your choice (1-9): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1:
                        performAddition();
                        break;
                    case 2:
                        performSubtraction();
                        break;
                    case 3:
                        performMultiplication();
                        break;
                    case 4:
                        performDivision();
                        break;
                    case 5:
                        performModulo();
                        break;
                    case 6:
                        performPower();
                        break;
                    case 7:
                        performSquareRoot();
                        break;
                    case 8:
                        performAbsolute();
                        break;
                    case 9:
                        running = false;
                        System.out.println("\nThank you for using the Java Calculator. Goodbye!");
                        break;
                    default:
                        System.out.println("\nInvalid choice! Please enter a number between 1 and 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input! Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("\nError: " + e.getMessage());
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the calculator menu.
     */
    private static void displayMenu() {
        System.out.println("\n--- CALCULATOR MENU ---");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Modulo (%)");
        System.out.println("6. Power (x^y)");
        System.out.println("7. Square Root (√)");
        System.out.println("8. Absolute Value (|x|)");
        System.out.println("9. Exit");
    }
    
    /**
     * Gets a valid double input from the user.
     * @param prompt The prompt to display
     * @return The valid double value entered by the user
     */
    private static double getNumberInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid number (e.g., 5, 3.14, -2.5).");
            }
        }
    }
    
    /**
     * Performs addition operation.
     */
    private static void performAddition() {
        System.out.println("\n--- ADDITION ---");
        double num1 = getNumberInput("Enter first number: ");
        double num2 = getNumberInput("Enter second number: ");
        double result = calculator.add(num1, num2);
        System.out.printf("%.2f + %.2f = %.2f%n", num1, num2, result);
    }
    
    /**
     * Performs subtraction operation.
     */
    private static void performSubtraction() {
        System.out.println("\n--- SUBTRACTION ---");
        double num1 = getNumberInput("Enter first number: ");
        double num2 = getNumberInput("Enter second number: ");
        double result = calculator.subtract(num1, num2);
        System.out.printf("%.2f - %.2f = %.2f%n", num1, num2, result);
    }
    
    /**
     * Performs multiplication operation.
     */
    private static void performMultiplication() {
        System.out.println("\n--- MULTIPLICATION ---");
        double num1 = getNumberInput("Enter first number: ");
        double num2 = getNumberInput("Enter second number: ");
        double result = calculator.multiply(num1, num2);
        System.out.printf("%.2f × %.2f = %.2f%n", num1, num2, result);
    }
    
    /**
     * Performs division operation.
     */
    private static void performDivision() {
        System.out.println("\n--- DIVISION ---");
        double num1 = getNumberInput("Enter dividend: ");
        double num2;
        
        while (true) {
            num2 = getNumberInput("Enter divisor: ");
            if (num2 != 0) {
                break;
            }
            System.out.println("Divisor cannot be zero! Please enter a non-zero number.");
        }
        
        double result = calculator.divide(num1, num2);
        System.out.printf("%.2f ÷ %.2f = %.2f%n", num1, num2, result);
    }
    
    /**
     * Performs modulo operation.
     */
    private static void performModulo() {
        System.out.println("\n--- MODULO ---");
        double num1 = getNumberInput("Enter dividend: ");
        double num2;
        
        while (true) {
            num2 = getNumberInput("Enter divisor: ");
            if (num2 != 0) {
                break;
            }
            System.out.println("Divisor cannot be zero! Please enter a non-zero number.");
        }
        
        double result = calculator.modulo(num1, num2);
        System.out.printf("%.2f %% %.2f = %.2f%n", num1, num2, result);
    }
    
    /**
     * Performs power operation.
     */
    private static void performPower() {
        System.out.println("\n--- POWER ---");
        double base = getNumberInput("Enter base: ");
        double exponent = getNumberInput("Enter exponent: ");
        double result = calculator.power(base, exponent);
        System.out.printf("%.2f ^ %.2f = %.2f%n", base, exponent, result);
    }
    
    /**
     * Performs square root operation.
     */
    private static void performSquareRoot() {
        System.out.println("\n--- SQUARE ROOT ---");
        double num;
        
        while (true) {
            num = getNumberInput("Enter number: ");
            if (num >= 0) {
                break;
            }
            System.out.println("Cannot calculate square root of a negative number! Please enter a non-negative number.");
        }
        
        double result = calculator.squareRoot(num);
        System.out.printf("√%.2f = %.2f%n", num, result);
    }
    
    /**
     * Performs absolute value operation.
     */
    private static void performAbsolute() {
        System.out.println("\n--- ABSOLUTE VALUE ---");
        double num = getNumberInput("Enter number: ");
        double result = calculator.absolute(num);
        System.out.printf("|%.2f| = %.2f%n", num, result);
    }
}
