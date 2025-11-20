package task4_part2;

public class Calculator {
    private final double variableA;
    private final double variableB;
    private final char operation;

    public Calculator(double variableA, double variableB, char operation) {
        this.variableA = variableA;
        this.variableB = variableB;
        this.operation = operation;
    }

    public double calculate() {
        switch (operation) {
            case '+':
                return variableA + variableB;
            case '-':
                return variableA - variableB;
            case '*':
                return variableA * variableB;
            case '/':
                if (variableB == 0) {
                    throw new ArithmeticException("Division by zero is not allowed");
                }
                return variableA / variableB;
            default:
                throw new IllegalArgumentException("Invalid operation: " + operation);
        }
    }
}

