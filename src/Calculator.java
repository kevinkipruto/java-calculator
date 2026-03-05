/**
 * Calculator class that provides basic arithmetic operations.
 */
public class Calculator {
    
    /**
     * Adds two numbers.
     * @param a First number
     * @param b Second number
     * @return Sum of a and b
     */
    public double add(double a, double b) {
        return a + b;
    }
    
    /**
     * Subtracts two numbers.
     * @param a First number
     * @param b Second number
     * @return Difference of a and b (a - b)
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers.
     * @param a First number
     * @param b Second number
     * @return Product of a and b
     */
    public double multiply(double a, double b) {
        return a * b;
    }
    
    /**
     * Divides two numbers.
     * @param a Dividend
     * @param b Divisor
     * @return Quotient of a divided by b
     * @throws ArithmeticException if divisor is zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }
    
    /**
     * Calculates the remainder of division (modulo).
     * @param a Dividend
     * @param b Divisor
     * @return Remainder of a divided by b
     * @throws ArithmeticException if divisor is zero
     */
    public double modulo(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot calculate modulo with zero divisor!");
        }
        return a % b;
    }
    
    /**
     * Calculates the power of a number.
     * @param base Base number
     * @param exponent Exponent
     * @return base raised to the power of exponent
     */
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    /**
     * Calculates the square root of a number.
     * @param a Number
     * @return Square root of a
     * @throws IllegalArgumentException if number is negative
     */
    public double squareRoot(double a) {
        if (a < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of a negative number!");
        }
        return Math.sqrt(a);
    }
    
    /**
     * Calculates the absolute value of a number.
     * @param a Number
     * @return Absolute value of a
     */
    public double absolute(double a) {
        return Math.abs(a);
    }
}