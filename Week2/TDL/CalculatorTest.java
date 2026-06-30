package com.fse.tdd;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    // Exercise 4: Setup method (Test Fixture)
    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    // Exercise 4: Teardown method (Test Fixture)
    @AfterEach
    public void tearDown() {
        calculator = null;
    }

    // Exercise 1 & 3: Basic Testing and Assertions using AAA Pattern
    @Test
    public void testAdd() {
        // Arrange
        int a = 10;
        int b = 20;

        // Act
        int result = calculator.add(a, b);

        // Assert
        assertEquals(30, result, "10 + 20 should equal 30");
    }

    @Test
    public void testDivideByZeroThrowsException() {
        // Arrange, Act & Assert
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        }, "Dividing by zero should throw ArithmeticException");
    }
}