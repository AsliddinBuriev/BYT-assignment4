package task4_part2;

public class Program {
    public static void main(String[] args) {
        Calculator addCalculator = new Calculator(10, 5, '+');
        System.out.println("Addition Result: "  + addCalculator.calculate());

        Calculator subtractCalculator = new Calculator(10, 5, '-');
        System.out.println("Subtraction Result: " + subtractCalculator.calculate());

        Calculator multiplyCalculator = new Calculator(10, 5, '*');
        System.out.println("Multiplication result: " + multiplyCalculator.calculate());

        Calculator divideCalculator = new Calculator(10, 5, '/');
        System.out.println("Division result: " + divideCalculator.calculate());

        Calculator decimalCalculator = new Calculator(7.5, 2.5, '*');
        System.out.println("Multiplication result: "  + decimalCalculator.calculate());

        Calculator negativeCalculator = new Calculator(-10, 5, '+');
        System.out.println("Addition result: " + negativeCalculator.calculate());

        try {
            Calculator divideByZero = new Calculator(10, 0, '/');
            System.out.println("Division by zero result: " + divideByZero.calculate());
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Calculator invalidOperation = new Calculator(10, 5, '%');
            System.out.println("Invalid operation: " + invalidOperation.calculate());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
