package com.campusmate.calculator;

import java.util.Scanner;

/**
 * Menu-driven demonstration application for Experiment 3 (Method Overloading).
 * Allows students to interactively test all overloaded calculate() signatures
 * and observe input validations and error handling.
 */
public class ScientificCalculatorDemo {

    public static void main(String[] args) {
        ScientificCalculator calculator = new ScientificCalculator();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("======================================================================");
        System.out.println("  🧮 EXPERIMENT 3: METHOD OVERLOADING (SCIENTIFIC CALCULATOR)         ");
        System.out.println("======================================================================");
        System.out.println("Demonstrating Compile-Time Polymorphism using multiple calculate() methods.\n");

        while (running) {
            System.out.println("------------------------- CALCULATOR MENU ----------------------------");
            System.out.println("1. Integer Addition:        calculate(int a, int b, \"+\")");
            System.out.println("2. Integer Subtraction:     calculate(int a, int b, \"-\")");
            System.out.println("3. Trigonometric Function:  calculate(String op, double angle)");
            System.out.println("4. Logarithmic Function:    calculate(double val, String type)");
            System.out.println("5. Matrix Addition:         calculate(int[][] a, int[][] b)");
            System.out.println("6. Demonstrate Validation:  Invalid Matrix & Negative Logarithm");
            System.out.println("7. Run Complete Automated Test Suite (All Overloads)");
            System.out.println("8. Exit to Main");
            System.out.println("----------------------------------------------------------------------");
            System.out.print("Enter your choice (1-8): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": {
                    System.out.print("Enter first integer (a): ");
                    int a = readInt(scanner);
                    System.out.print("Enter second integer (b): ");
                    int b = readInt(scanner);
                    int result = calculator.calculate(a, b, "+");
                    System.out.printf(">> Result: calculate(%d, %d, \"+\") = %d%n%n", a, b, result);
                    break;
                }
                case "2": {
                    System.out.print("Enter first integer (a): ");
                    int a = readInt(scanner);
                    System.out.print("Enter second integer (b): ");
                    int b = readInt(scanner);
                    int result = calculator.calculate(a, b, "-");
                    System.out.printf(">> Result: calculate(%d, %d, \"-\") = %d%n%n", a, b, result);
                    break;
                }
                case "3": {
                    System.out.print("Enter trigonometric function (sin, cos, tan): ");
                    String fn = scanner.nextLine().trim();
                    System.out.print("Enter angle in degrees (e.g. 30, 45, 90): ");
                    double angle = readDouble(scanner);
                    try {
                        double result = calculator.calculate(fn, angle);
                        System.out.printf(">> Result: calculate(\"%s\", %.2f°) = %.6f%n%n", fn, angle, result);
                    } catch (IllegalArgumentException ex) {
                        System.out.println(">> ⚠️ Error: " + ex.getMessage() + "\n");
                    }
                    break;
                }
                case "4": {
                    System.out.print("Enter positive number (> 0): ");
                    double val = readDouble(scanner);
                    System.out.print("Enter logarithm base type (log10 or ln): ");
                    String logType = scanner.nextLine().trim();
                    try {
                        double result = calculator.calculate(val, logType);
                        System.out.printf(">> Result: calculate(%.4f, \"%s\") = %.6f%n%n", val, logType, result);
                    } catch (IllegalArgumentException ex) {
                        System.out.println(">> ⚠️ Error: " + ex.getMessage() + "\n");
                    }
                    break;
                }
                case "5": {
                    System.out.println("\n--- Demonstrating Matrix Addition (2x2 Matrices) ---");
                    int[][] matA = { { 2, 4 }, { 6, 8 } };
                    int[][] matB = { { 1, 3 }, { 5, 7 } };

                    System.out.println("Matrix A (2x2):");
                    ScientificCalculator.printMatrix(matA);
                    System.out.println("Matrix B (2x2):");
                    ScientificCalculator.printMatrix(matB);

                    int[][] sum = calculator.calculate(matA, matB);
                    System.out.println("Sum Matrix = calculate(matrixA, matrixB):");
                    ScientificCalculator.printMatrix(sum);
                    System.out.println();
                    break;
                }
                case "6": {
                    runValidationDemonstrations(calculator);
                    break;
                }
                case "7": {
                    runAutomatedTestSuite(calculator);
                    break;
                }
                case "8": {
                    System.out.println("Exiting Scientific Calculator menu.\n");
                    running = false;
                    break;
                }
                default:
                    System.out.println("Invalid selection. Please choose an option between 1 and 8.\n");
            }
        }
    }

    /**
     * Demonstrates input validation for invalid matrix dimensions and invalid logarithm inputs.
     */
    public static void runValidationDemonstrations(ScientificCalculator calculator) {
        System.out.println("\n======================================================================");
        System.out.println("  INPUT VALIDATION & DEFENSIVE ERROR HANDLING TESTS");
        System.out.println("======================================================================");

        // Test 1: Incompatible Matrix Addition (2x3 + 2x2)
        System.out.println("\n[Test 1] Attempting Matrix Addition with Incompatible Dimensions:");
        int[][] matrix2x3 = { { 1, 2, 3 }, { 4, 5, 6 } };
        int[][] matrix2x2 = { { 10, 20 }, { 30, 40 } };

        System.out.println("Matrix A [2 rows x 3 columns]:");
        ScientificCalculator.printMatrix(matrix2x3);
        System.out.println("Matrix B [2 rows x 2 columns]:");
        ScientificCalculator.printMatrix(matrix2x2);

        try {
            System.out.println("Calling: calculator.calculate(matrix2x3, matrix2x2)...");
            calculator.calculate(matrix2x3, matrix2x2);
        } catch (IllegalArgumentException ex) {
            System.out.println(">> ✔ Caught Expected Exception: " + ex.getMessage());
        }

        // Test 2: Invalid Logarithm Input (Negative Number)
        System.out.println("\n[Test 2] Attempting Logarithm on Negative Input (value = -10.0):");
        try {
            System.out.println("Calling: calculator.calculate(-10.0, \"log10\")...");
            calculator.calculate(-10.0, "log10");
        } catch (IllegalArgumentException ex) {
            System.out.println(">> ✔ Caught Expected Exception: " + ex.getMessage());
        }

        // Test 3: Invalid Logarithm Input (Zero)
        System.out.println("\n[Test 3] Attempting Logarithm on Zero Input (value = 0.0):");
        try {
            System.out.println("Calling: calculator.calculate(0.0, \"ln\")...");
            calculator.calculate(0.0, "ln");
        } catch (IllegalArgumentException ex) {
            System.out.println(">> ✔ Caught Expected Exception: " + ex.getMessage());
        }

        // Test 4: Undefined Trigonometric Input (tan 90°)
        System.out.println("\n[Test 4] Attempting Undefined Tangent at 90° (asymptote):");
        try {
            System.out.println("Calling: calculator.calculate(\"tan\", 90.0)...");
            calculator.calculate("tan", 90.0);
        } catch (IllegalArgumentException ex) {
            System.out.println(">> ✔ Caught Expected Exception: " + ex.getMessage());
        }
        System.out.println();
    }

    /**
     * Executes all overloaded methods in a clean batch test.
     */
    public static void runAutomatedTestSuite(ScientificCalculator calculator) {
        System.out.println("\n======================================================================");
        System.out.println("  AUTOMATED TEST SUITE: ALL OVERLOADED calculate() METHODS");
        System.out.println("======================================================================");

        // 1. Integer Overloads
        System.out.println("\n1. Integer Overloads:");
        int addResult = calculator.calculate(45, 15, "+");
        int subResult = calculator.calculate(45, 15, "-");
        System.out.printf("   calculate(45, 15, \"+\") -> %d%n", addResult);
        System.out.printf("   calculate(45, 15, \"-\") -> %d%n", subResult);

        // 2. Double Trigonometric Overloads
        System.out.println("\n2. Double Trigonometric Overloads:");
        System.out.printf("   calculate(\"sin\", 30.0°) -> %.6f (Expected: 0.500000)%n", calculator.calculate("sin", 30.0));
        System.out.printf("   calculate(\"cos\", 60.0°) -> %.6f (Expected: 0.500000)%n", calculator.calculate("cos", 60.0));
        System.out.printf("   calculate(\"tan\", 45.0°) -> %.6f (Expected: 1.000000)%n", calculator.calculate("tan", 45.0));

        // 3. Double Logarithmic Overloads
        System.out.println("\n3. Double Logarithmic Overloads:");
        System.out.printf("   calculate(100.0, \"log10\") -> %.6f (Expected: 2.000000)%n", calculator.calculate(100.0, "log10"));
        System.out.printf("   calculate(2.71828, \"ln\")  -> %.6f (Expected ~ 1.000000)%n", calculator.calculate(2.71828, "ln"));

        // 4. Matrix Addition Overload
        System.out.println("\n4. Matrix Addition Overload [int[][] calculate(int[][], int[][])]:");
        int[][] matA = {
            { 1, 2, 3 },
            { 4, 5, 6 }
        };
        int[][] matB = {
            { 7, 8, 9 },
            { 1, 2, 3 }
        };
        System.out.println("   Matrix A (2x3):");
        ScientificCalculator.printMatrix(matA);
        System.out.println("   Matrix B (2x3):");
        ScientificCalculator.printMatrix(matB);

        int[][] matSum = calculator.calculate(matA, matB);
        System.out.println("   Sum Matrix = calculate(A, B):");
        ScientificCalculator.printMatrix(matSum);

        // 5. Run validation edge cases
        runValidationDemonstrations(calculator);
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid integer. Please re-enter: ");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please re-enter: ");
            }
        }
    }
}
