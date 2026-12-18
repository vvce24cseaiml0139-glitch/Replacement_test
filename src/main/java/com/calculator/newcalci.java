package com.calculator;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Provides basic double-precision arithmetic operations and an interactive console menu.
 */
public class newcalci {

    /**
     * Returns the sum of two numbers.
     *
     * @param a first operand
     * @param b second operand
     * @return a + b
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Returns the difference of two numbers.
     *
     * @param a first operand
     * @param b second operand
     * @return a - b
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Returns the product of two numbers.
     *
     * @param a first operand
     * @param b second operand
     * @return a * b
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Returns the quotient of two numbers.
     *
     * @param a dividend
     * @param b divisor
     * @return a / b
     * @throws IllegalArgumentException if divisor is zero
     */
    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return a / b;
    }

    /**
     * Launches the interactive console calculator using standard input and output.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        run(System.in, System.out);
    }

    /**
     * Runs the calculator menu loop against the provided streams.
     *
     * @param in  input stream for user choices and operands
     * @param out output stream for menus, prompts, and results
     */
    public static void run(InputStream in, PrintStream out) {
        newcalci calculator = new newcalci();
        try (Scanner scanner = new Scanner(in)) {
            while (true) {
                printMenu(out);
                if (!scanner.hasNextLine()) {
                    break;
                }
                String choice = scanner.nextLine().trim();
                if ("5".equals(choice)) {
                    out.println("Goodbye!");
                    break;
                }
                if (!isSupportedOperation(choice)) {
                    out.println("Invalid choice. Please enter 1-5.");
                    continue;
                }
                executeChoice(choice, calculator, scanner, out);
            }
        }
    }

    private static void printMenu(PrintStream out) {
        out.println();
        out.println("=== Simple Calculator ===");
        out.println("1. Add");
        out.println("2. Subtract");
        out.println("3. Multiply");
        out.println("4. Divide");
        out.println("5. Exit");
        out.print("Choose an option (1-5): ");
    }

    private static boolean isSupportedOperation(String choice) {
        return "1".equals(choice) || "2".equals(choice)
                || "3".equals(choice) || "4".equals(choice);
    }

    private static void executeChoice(
            String choice, newcalci calculator, Scanner scanner, PrintStream out) {
        Double first = readOperand("Enter first number: ", scanner, out);
        if (first == null) {
            return;
        }
        Double second = readOperand("Enter second number: ", scanner, out);
        if (second == null) {
            return;
        }

        try {
            double result = switch (choice) {
                case "1" -> calculator.add(first, second);
                case "2" -> calculator.subtract(first, second);
                case "3" -> calculator.multiply(first, second);
                case "4" -> calculator.divide(first, second);
                default -> throw new IllegalStateException("Unexpected choice: " + choice);
            };
            out.printf("Result: %.4f%n", result);
        } catch (IllegalArgumentException ex) {
            out.println("Error: " + ex.getMessage());
        }
    }

    private static Double readOperand(String prompt, Scanner scanner, PrintStream out) {
        out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        String line = scanner.nextLine().trim();
        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException ex) {
            out.println("Invalid number: " + line);
            return null;
        }
    }
}
