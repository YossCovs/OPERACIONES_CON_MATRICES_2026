/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrixprocessor;

/**
 *
 * @author Yoss
 */
public class MatrixProcessor {

      public static void main(String[] args) {
        // Matriz A de tamaño 3x3
        double[][] matrizA = {
            {4, -5, -1},
            {6, 7, 6},
            {2, 8, -7}
        };
        // Matriz B de tamaño 3x3
        double[][] matrizB = {
            {7, -4, 2},
            {-5, 3, 6},
            {8, 7, 9}
        };

        // Suma
        System.out.println("--- Resultado Suma (A + B) ---");
        imprimir(sumar(matrizA, matrizB));

        // Resta
        System.out.println("--- Resultado Resta (A - B) ---");
        imprimir(restar(matrizA, matrizB));

        // Multiplicación
        System.out.println("--- Resultado Multiplicación (A x B) ---");
        imprimir(multiplicar(matrizA, matrizB));
    }

    /**
     * Suma dos matrices de dimensiones idénticas.
     */
    public static double[][] sumar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        double[][] res = new double[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                res[i][j] = a[i][j] + b[i][j];
            }
        }
        return res;
    }

    /**
     * Resta dos matrices de dimensiones idénticas.
     */
    public static double[][] restar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        double[][] res = new double[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                res[i][j] = a[i][j] - b[i][j];
            }
        }
        return res;
    }

    /**
     * Multiplica dos matrices compatibles en dimensiones.
     */
    public static double[][] multiplicar(double[][] a, double[][] b) {
        int filasA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        double[][] res = new double[filasA][colsB];
        for (int i = 0; i < filasA; i++) {
            for (int j = 0; j < colsB; j++) {
                double acumulador = 0.0;
                for (int k = 0; k < colsA; k++) {
                    acumulador += a[i][k] * b[k][j];
                }
                res[i][j] = acumulador;
            }
        }
        return res;
    }

    /**
     * Imprime de forma ordenada la matriz resultante en consola.
     */
    public static void imprimir(double[][] matriz) {
        for (double[] fila : matriz) {
            System.out.print("[ ");
            for (double val : fila) {
                System.out.print(val + "  ");
            }
            System.out.println("]");
        }
        System.out.println();
    }
}
        
    

