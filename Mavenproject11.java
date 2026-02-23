/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject11;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Mavenproject11 {

    public static void main(String[] args) {
        // Crear una matriz de tamaño 5x5
        try ( // INICIO
                Scanner teclado = new Scanner(System.in)) {
            // Crear una matriz de tamaño 5x5
            int[][] matriz = new int[5][5];
            // Para cada fila desde 0 hasta 4:
            for (int fila = 0; fila < 5; fila++) {
                // Para cada columna desde 0 hasta 4:
                for (int columna = 0; columna < 5; columna++) {
                    // Pedir al usuario un número
                    System.out.print("Ingrese el número para la posición [" + fila + "][" + columna + "]: ");
                    // Guardar el número en la matriz
                    matriz[fila][columna] = teclado.nextInt();
                }
            }
            // Mostrar "Matriz ingresada:"
            System.out.println("\nMatriz ingresada:");
            // Para cada fila desde 0 hasta 4:
            for (int fila = 0; fila < 5; fila++) {
                // Para cada columna desde 0 hasta 4:
                for (int columna = 0; columna < 5; columna++) {
                    // Mostrar el valor con una tabulación para formato de tabla
                    System.out.print(matriz[fila][columna] + "\t");
                }
                // Saltar de línea al terminar cada fila
                System.out.println();
            }
            // Cerrar el scanner
            // FIN
        }
                  
                 }
 }

                    

