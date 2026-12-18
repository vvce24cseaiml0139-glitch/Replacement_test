package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class newcalcitest {

    private static final double DELTA = 1e-9;
    private newcalci calculator;

    @BeforeEach
    void setUp() {
        calculator = new newcalci();
    }

    @Test
    void addPositiveNegativeAndZero() {
        assertEquals(8.0, calculator.add(5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.add(-5.0, 3.0), DELTA);
        assertEquals(-8.0, calculator.add(-5.0, -3.0), DELTA);
        assertEquals(5.0, calculator.add(5.0, 0.0), DELTA);
    }

    @Test
    void subtractPositiveNegativeAndZero() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
        assertEquals(-8.0, calculator.subtract(-5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.subtract(-5.0, -3.0), DELTA);
        assertEquals(5.0, calculator.subtract(5.0, 0.0), DELTA);
    }

    @Test
    void multiplyPositiveNegativeAndZero() {
        assertEquals(15.0, calculator.multiply(5.0, 3.0), DELTA);
        assertEquals(-15.0, calculator.multiply(-5.0, 3.0), DELTA);
        assertEquals(15.0, calculator.multiply(-5.0, -3.0), DELTA);
        assertEquals(0.0, calculator.multiply(5.0, 0.0), DELTA);
    }

    @Test
    void dividePositiveNegativeAndZeroDividend() {
        assertEquals(2.5, calculator.divide(5.0, 2.0), DELTA);
        assertEquals(-2.5, calculator.divide(-5.0, 2.0), DELTA);
        assertEquals(2.5, calculator.divide(-5.0, -2.0), DELTA);
        assertEquals(0.0, calculator.divide(0.0, 5.0), DELTA);
    }

    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        IllegalArgumentException positiveZeroEx = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0)
        );
        assertEquals("Cannot divide by zero.", positiveZeroEx.getMessage());

        IllegalArgumentException negativeZeroEx = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, -0.0)
        );
        assertEquals("Cannot divide by zero.", negativeZeroEx.getMessage());
    }

    @Test
    void consoleExecutesAllOperationsAndExits() {
        String input = String.join("\n",
                "1", "4", "2",
                "2", "10", "3",
                "3", "3", "5",
                "4", "9", "2",
                "5", ""
        );
        String output = runWithInput(input);
        assertTrue(output.contains("Result: 6.0000"));
        assertTrue(output.contains("Result: 7.0000"));
        assertTrue(output.contains("Result: 15.0000"));
        assertTrue(output.contains("Result: 4.5000"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void consoleHandlesInvalidChoiceInvalidNumbersAndDivideByZero() {
        String input = String.join("\n",
                "9",
                "1", "abc",
                "1", "5", "xyz",
                "4", "8", "0",
                "5", ""
        );
        String output = runWithInput(input);
        assertTrue(output.contains("Invalid choice. Please enter 1-5."));
        assertTrue(output.contains("Invalid number: abc"));
        assertTrue(output.contains("Invalid number: xyz"));
        assertTrue(output.contains("Error: Cannot divide by zero."));
    }

    @Test
    void consoleExitsGracefullyOnEndOfStream() {
        String output = runWithInput("1\n5\n");
        assertTrue(output.contains("=== Simple Calculator ==="));
    }

    private String runWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outBytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outBytes, true, StandardCharsets.UTF_8);
        newcalci.run(in, out);
        return outBytes.toString(StandardCharsets.UTF_8);
    }
}
