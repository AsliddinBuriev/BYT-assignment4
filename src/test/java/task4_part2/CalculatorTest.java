package task4_part2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private final double DELTA = 0.001;

    @Test
    public void testAdditionPositiveNumbers() {
        Calculator calculator = new Calculator(10, 5, '+');
        assertEquals(15.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testAdditionNegativeNumbers() {
        Calculator calculator = new Calculator(-10, -5, '+');
        assertEquals(-15.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testAdditionMixedNumbers() {
        Calculator calculator = new Calculator(10, -5, '+');
        assertEquals(5.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testAdditionWithZero() {
        Calculator calculator = new Calculator(10, 0, '+');
        assertEquals(10.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testAdditionDecimalNumbers() {
        Calculator calculator = new Calculator(7.5, 2.5, '+');
        assertEquals(10.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testSubtractionPositiveNumbers() {
        Calculator calculator = new Calculator(10, 5, '-');
        assertEquals(5.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testSubtractionNegativeNumbers() {
        Calculator calculator = new Calculator(-10, -5, '-');
        assertEquals(-5.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testSubtractionResultNegative() {
        Calculator calculator = new Calculator(5, 10, '-');
        assertEquals(-5.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testSubtractionWithZero() {
        Calculator calculator = new Calculator(10, 0, '-');
        assertEquals(10.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testSubtractionDecimalNumbers() {
        Calculator calculator = new Calculator(7.5, 2.5, '-');
        assertEquals(5.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testMultiplicationPositiveNumbers() {
        Calculator calculator = new Calculator(10, 5, '*');
        assertEquals(50.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testMultiplicationNegativeNumbers() {
        Calculator calculator = new Calculator(-10, -5, '*');
        assertEquals(50.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testMultiplicationMixedNumbers() {
        Calculator calculator = new Calculator(10, -5, '*');
        assertEquals(-50.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testMultiplicationByZero() {
        Calculator calculator = new Calculator(10, 0, '*');
        assertEquals(0.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testMultiplicationDecimalNumbers() {
        Calculator calculator = new Calculator(7.5, 2.5, '*');
        assertEquals(18.75, calculator.calculate(), DELTA);
    }

    @Test
    public void testDivisionPositiveNumbers() {
        Calculator calculator = new Calculator(10, 5, '/');
        assertEquals(2.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testDivisionNegativeNumbers() {
        Calculator calculator = new Calculator(-10, -5, '/');
        assertEquals(2.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testDivisionMixedNumbers() {
        Calculator calculator = new Calculator(10, -5, '/');
        assertEquals(-2.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testDivisionDecimalNumbers() {
        Calculator calculator = new Calculator(7.5, 2.5, '/');
        assertEquals(3.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testDivisionResultDecimal() {
        Calculator calculator = new Calculator(10, 3, '/');
        assertEquals(3.333, calculator.calculate(), DELTA);
    }

    @Test
    public void testDivisionByZero() {
        Calculator calculator = new Calculator(10, 0, '/');
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            calculator.calculate();
        });
        assertEquals("Division by zero is not allowed", exception.getMessage());
    }

    @Test
    public void testDivisionZeroByNumber() {
        Calculator calculator = new Calculator(0, 5, '/');
        assertEquals(0.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testInvalidOperationPercent() {
        Calculator calculator = new Calculator(10, 5, '%');
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate();
        });
        assertEquals("Invalid operation: %", exception.getMessage());
    }

    @Test
    public void testInvalidOperationCaret() {
        Calculator calculator = new Calculator(10, 5, '^');
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate();
        });
        assertEquals("Invalid operation: ^", exception.getMessage());
    }

    @Test
    public void testInvalidOperationLetter() {
        Calculator calculator = new Calculator(10, 5, 'a');
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate();
        });
        assertEquals("Invalid operation: a", exception.getMessage());
    }

    @Test
    public void testLargeNumbers() {
        Calculator calculator = new Calculator(1000000, 2000000, '+');
        assertEquals(3000000.0, calculator.calculate(), DELTA);
    }

    @Test
    public void testVerySmallDecimalNumbers() {
        Calculator calculator = new Calculator(0.0001, 0.0002, '+');
        assertEquals(0.0003, calculator.calculate(), DELTA);
    }

    @Test
    public void testDoubleMaxValue() {
        Calculator calculator = new Calculator(Double.MAX_VALUE, 0, '+');
        assertEquals(Double.MAX_VALUE, calculator.calculate(), DELTA);
    }

    @Test
    public void testDoubleMinValue() {
        Calculator calculator = new Calculator(Double.MIN_VALUE, 0, '+');
        assertEquals(Double.MIN_VALUE, calculator.calculate());
    }

    @Test
    public void testMultiplicationResultOverflow() {
        Calculator calculator = new Calculator(Double.MAX_VALUE, 2, '*');
        assertEquals(Double.POSITIVE_INFINITY, calculator.calculate());
    }

    @Test
    public void testNegativeZeroDivision() {
        Calculator calculator = new Calculator(-10, 0, '/');
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            calculator.calculate();
        });
        assertEquals("Division by zero is not allowed", exception.getMessage());
    }
}