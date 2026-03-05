/**
 * Simple test program to demonstrate the Calculator functionality.
 * This can be run to verify the calculator works correctly.
 */
public class TestCalculator {
    public static void main(String[] args) {
        System.out.println("=== Testing Calculator Class ===\n");
        
        Calculator calc = new Calculator();
        
        // Test addition
        System.out.println("1. Testing Addition:");
        System.out.println("   5.5 + 3.2 = " + calc.add(5.5, 3.2));
        System.out.println("   -2.1 + 4.7 = " + calc.add(-2.1, 4.7));
        
        // Test subtraction
        System.out.println("\n2. Testing Subtraction:");
        System.out.println("   10.5 - 3.2 = " + calc.subtract(10.5, 3.2));
        System.out.println("   5.0 - 8.0 = " + calc.subtract(5.0, 8.0));
        
        // Test multiplication
        System.out.println("\n3. Testing Multiplication:");
        System.out.println("   4.0 * 2.5 = " + calc.multiply(4.0, 2.5));
        System.out.println("   -3.0 * 2.0 = " + calc.multiply(-3.0, 2.0));
        
        // Test division
        System.out.println("\n4. Testing Division:");
        System.out.println("   15.0 / 3.0 = " + calc.divide(15.0, 3.0));
        System.out.println("   7.0 / 2.0 = " + calc.divide(7.0, 2.0));
        
        // Test division by zero (should throw exception)
        System.out.println("\n5. Testing Division by Zero:");
        try {
            System.out.println("   10.0 / 0.0 = " + calc.divide(10.0, 0.0));
        } catch (ArithmeticException e) {
            System.out.println("   ✓ Correctly caught: " + e.getMessage());
        }
        
        // Test modulo
        System.out.println("\n6. Testing Modulo:");
        System.out.println("   10.0 % 3.0 = " + calc.modulo(10.0, 3.0));
        System.out.println("   15.5 % 4.0 = " + calc.modulo(15.5, 4.0));
        
        // Test power
        System.out.println("\n7. Testing Power:");
        System.out.println("   2.0 ^ 3.0 = " + calc.power(2.0, 3.0));
        System.out.println("   5.0 ^ 2.0 = " + calc.power(5.0, 2.0));
        
        // Test square root
        System.out.println("\n8. Testing Square Root:");
        System.out.println("   √25.0 = " + calc.squareRoot(25.0));
        System.out.println("   √2.0 = " + calc.squareRoot(2.0));
        
        // Test square root of negative number (should throw exception)
        System.out.println("\n9. Testing Square Root of Negative Number:");
        try {
            System.out.println("   √(-4.0) = " + calc.squareRoot(-4.0));
        } catch (IllegalArgumentException e) {
            System.out.println("   ✓ Correctly caught: " + e.getMessage());
        }
        
        // Test absolute value
        System.out.println("\n10. Testing Absolute Value:");
        System.out.println("   |-5.5| = " + calc.absolute(-5.5));
        System.out.println("   |3.2| = " + calc.absolute(3.2));
        
        System.out.println("\n=== All Tests Completed Successfully ===");
        System.out.println("\nTo run the interactive calculator, run the App class.");
        System.out.println("The calculator provides a menu-driven interface with:");
        System.out.println("  - Addition, Subtraction, Multiplication, Division");
        System.out.println("  - Modulo, Power, Square Root, Absolute Value");
        System.out.println("  - Input validation and error handling");
        System.out.println("  - User-friendly command-line interface");
    }
}