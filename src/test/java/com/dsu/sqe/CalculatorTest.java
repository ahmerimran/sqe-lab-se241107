package com.dsu.sqe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void testAddPositiveNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testAddNegativeNumbers() {
        assertEquals(-5, calc.add(-2, -3));
    }

    @Test
    void testSubtractPositiveNumbers() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void testSubtractNegativeNumbers() {
        assertEquals(-2, calc.subtract(-5, -3));
    }

    @Test
    void testMultiplyPositiveNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void testMultiplyNegativeNumbers() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    void testDividePositiveNumbers() {
        assertEquals(5, calc.divide(20, 4));
    }

    @Test
    void testDivideNegativeNumbers() {
        assertEquals(-5, calc.divide(-20, 4));
    }

    @Test
    void testDivideByZeroThrowsException() {
        assertThrows(ArithmeticException.class,
                     () -> calc.divide(10, 0));
    }
}
