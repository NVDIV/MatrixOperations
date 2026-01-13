package org.example;

public class MatrixOperations {

    public static void main(String[] args) {
        try {
            // Вхідні матриці A та B (тип double)
            double[][] matrixA = {
                    {1.5, 2.0, -1.0},
                    {0.0, 3.2, 4.1}
            };

            double[][] matrixB = {
                    {2.0, 1.0},
                    {-1.0, 0.5},
                    {3.0, 2.0}
            };

            // Матричний добуток C = A × B
            double[][] matrixC = multiplyMatrices(matrixA, matrixB);

            // Виведення матриці C
            System.out.println("Результат матричного добутку C = A × B:");
            printMatrix(matrixC);

            // Обчислення суми найбільших елементів кожного рядка матриці C
            double sumOfMaxElements = sumOfMaxElementsInRows(matrixC);

            // Виведення результату другої дії
            System.out.println(
                    "\nСума найбільших елементів кожного рядка матриці C: "
                            + sumOfMaxElements
            );

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка вхідних даних: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Матриця не може бути null.");
        } catch (Exception e) {
            System.err.println("Невідома помилка: " + e.getMessage());
        }
    }

    /**
     * Метод для множення двох матриць.
     */
    private static double[][] multiplyMatrices(double[][] matrixA, double[][] matrixB) {
        if (matrixA.length == 0 || matrixB.length == 0) {
            throw new IllegalArgumentException("Матриці не повинні бути порожніми.");
        }

        int columnsA = matrixA[0].length;
        int rowsB = matrixB.length;

        if (columnsA != rowsB) {
            throw new IllegalArgumentException(
                    "Кількість стовпців матриці A повинна дорівнювати кількості рядків матриці B."
            );
        }

        int rowsA = matrixA.length;
        int columnsB = matrixB[0].length;

        double[][] result = new double[rowsA][columnsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < columnsB; j++) {
                for (int k = 0; k < columnsA; k++) {
                    result[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }

        return result;
    }

    /**
     * Метод для обчислення суми найбільших елементів кожного рядка матриці.
     */
    private static double sumOfMaxElementsInRows(double[][] matrix) {
        double sum = 0.0;

        for (double[] row : matrix) {
            if (row.length == 0) {
                throw new IllegalArgumentException("Рядок матриці не може бути порожнім.");
            }

            double maxElement = row[0];
            for (double value : row) {
                if (value > maxElement) {
                    maxElement = value;
                }
            }
            sum += maxElement;
        }

        return sum;
    }

    /**
     * Метод для виведення матриці на екран.
     */
    private static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%8.2f ", value);
            }
            System.out.println();
        }
    }
}
