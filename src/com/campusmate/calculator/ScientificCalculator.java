package com.campusmate.calculator;

/**
 * Laboratory Experiment 3: Method Overloading & Mathematical Operations
 * 
 * The ScientificCalculator class demonstrates Compile-Time Polymorphism
 * (Method Overloading) by defining multiple methods named 'calculate' with
 * distinct parameter lists (different types, counts, and sequence).
 * 
 * Strict Constraint: Pure Core Java (Zero external frameworks/libraries).
 */
public class ScientificCalculator {

    // =========================================================================
    // 1. Integer Calculations (Overloaded Signature 1)
    // =========================================================================

    /**
     * Overloaded calculate() for 2 integer operands and an operation string.
     * Demonstrates compile-time resolution for primitive integer types.
     * 
     * @param a         First integer operand
     * @param b         Second integer operand
     * @param operation Operation symbol: "+" for addition, "-" for subtraction
     * @return Integer result of the operation
     * @throws IllegalArgumentException if an unsupported operation is passed
     */
    public int calculate(int a, int b, String operation) {
        if (operation == null) {
            throw new IllegalArgumentException("Operation symbol cannot be null.");
        }

        switch (operation.trim()) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            default:
                throw new IllegalArgumentException("Unsupported integer operation: '" + operation + "'. Allowed: '+' or '-'.");
        }
    }

    // =========================================================================
    // 2. Double Calculations: Trigonometric & Logarithmic (Overloaded Signatures)
    // =========================================================================

    /**
     * Overloaded calculate() for Trigonometric operations.
     * Signature: (String operation, double angleInDegrees)
     * 
     * @param operation      Trigonometric function ("sin", "cos", "tan")
     * @param angleInDegrees Angle in degrees (automatically converted to radians)
     * @return Calculated trigonometric value
     * @throws IllegalArgumentException for invalid functions or undefined angles
     */
    public double calculate(String operation, double angleInDegrees) {
        if (operation == null) {
            throw new IllegalArgumentException("Trigonometric function cannot be null.");
        }

        String op = operation.trim().toLowerCase();
        double radians = Math.toRadians(angleInDegrees);

        switch (op) {
            case "sin":
                return Math.sin(radians);

            case "cos":
                return Math.cos(radians);

            case "tan":
                // Tangent is undefined at odd multiples of 90 degrees (90, 270, -90, etc.)
                double normalizedAngle = Math.abs(angleInDegrees % 180);
                if (Math.abs(normalizedAngle - 90.0) < 1e-9) {
                    throw new IllegalArgumentException("Math Error: tan(" + angleInDegrees + "°) is undefined (asymptote at 90°).");
                }
                return Math.tan(radians);

            default:
                throw new IllegalArgumentException("Unsupported trigonometric function: '" + operation + "'. Allowed: 'sin', 'cos', 'tan'.");
        }
    }

    /**
     * Overloaded calculate() for Logarithmic operations.
     * Signature: (double value, String logType)
     * 
     * @param value   Number to calculate logarithm for (must be strictly > 0)
     * @param logType "log10" (common log) or "ln" (natural log)
     * @return Logarithmic value
     * @throws IllegalArgumentException if value <= 0 or unsupported log type
     */
    public double calculate(double value, String logType) {
        if (logType == null) {
            throw new IllegalArgumentException("Logarithm type cannot be null.");
        }

        // Input validation: Logarithm is mathematically undefined for numbers <= 0
        if (value <= 0.0) {
            throw new IllegalArgumentException("Math Error: Logarithm undefined for non-positive input (" + value + "). Value must be > 0.");
        }

        String type = logType.trim().toLowerCase();
        switch (type) {
            case "log10":
            case "log":
                return Math.log10(value);

            case "ln":
                return Math.log(value);

            default:
                throw new IllegalArgumentException("Unsupported logarithm type: '" + logType + "'. Allowed: 'log10' or 'ln'.");
        }
    }

    // =========================================================================
    // 3. Matrix Calculations (Overloaded Signature 4)
    // =========================================================================

    /**
     * Overloaded calculate() for 2D Integer Matrix Addition.
     * Signature: (int[][] matrixA, int[][] matrixB)
     * 
     * @param matrixA First 2D integer matrix
     * @param matrixB Second 2D integer matrix
     * @return A new 2D integer array containing the element-wise sum
     * @throws IllegalArgumentException if matrices are null, empty, or have incompatible dimensions
     */
    public int[][] calculate(int[][] matrixA, int[][] matrixB) {
        // Validate null inputs
        if (matrixA == null || matrixB == null) {
            throw new IllegalArgumentException("Matrix inputs cannot be null.");
        }

        int rowsA = matrixA.length;
        int rowsB = matrixB.length;

        if (rowsA == 0 || rowsB == 0) {
            throw new IllegalArgumentException("Matrix cannot be empty (0 rows).");
        }

        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;

        // Dimension validation 1: Row count must match
        if (rowsA != rowsB) {
            throw new IllegalArgumentException(String.format(
                "Matrix Dimension Mismatch: Matrix A has %d rows, but Matrix B has %d rows. Addition requires identical dimensions.",
                rowsA, rowsB
            ));
        }

        // Dimension validation 2: Column count must match for every row
        for (int i = 0; i < rowsA; i++) {
            if (matrixA[i].length != colsA || matrixB[i].length != colsB) {
                throw new IllegalArgumentException("Ragged/Jagged matrix detected. All rows must have uniform column length.");
            }
            if (matrixA[i].length != matrixB[i].length) {
                throw new IllegalArgumentException(String.format(
                    "Column Mismatch at row %d: Matrix A has %d columns, Matrix B has %d columns.",
                    i, matrixA[i].length, matrixB[i].length
                ));
            }
        }

        // Perform element-wise matrix addition: C[i][j] = A[i][j] + B[i][j]
        int[][] result = new int[rowsA][colsA];
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsA; j++) {
                result[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        return result;
    }

    // =========================================================================
    // Helper Methods
    // =========================================================================

    /**
     * Utility method to print a 2D integer matrix in clean grid format.
     * 
     * @param matrix 2D integer array to print
     */
    public static void printMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            System.out.println("  [Empty Matrix]");
            return;
        }

        for (int[] row : matrix) {
            System.out.print("  [ ");
            for (int val : row) {
                System.out.printf("%4d ", val);
            }
            System.out.println("]");
        }
    }
}
