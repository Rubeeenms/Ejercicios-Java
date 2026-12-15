/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjerciciosAdicionales;

import java.util.Scanner;

/**
 *
 * @author mañana
 */
public class EjerciciosAdicionales {
    public static void main(String[] args) {
        
        /*
        Ventas mensuales (array 2D con totales y máximo/mínimo)
        
        Un comercio tiene 4 secciones y trabaja con datos de ventas de 6 meses.
        Crea una matriz ventas[4][6] donde cada fila representa una sección y cada
        columna un mes
        
        1. Pide al usuario que introduzca todas las ventas (enteros o double , a elegir).
        2. Muestra una tabla formateada con:
            - Las ventas.
            - La suma por sección (fila).
            - La suma por mes (columna).
        3. Calcula y muestra:
            - La sección con mayor venta total.
            - El mes con menor venta total.
        4. Calcula y muestra la venta media de todo el año (sobre los 24 datos).
        5. Extensión para subir nota: mostrar también la sección y mes exactos donde
            se produjo la venta más alta individual.
        */
// ==========================================================================================================================================================================\\
        
        int secciones = 4;
        int meses = 6;

        Scanner teclado = new Scanner(System.in);
        double[][] ventas = new double[secciones][meses];
        
        System.out.println("Introduce las ventas");
        for (int i = 0; i < secciones; i++) {
            for (int j = 0; j < meses; j++) {
                System.out.printf("Seccion %d, mes %d: ", i + 1, j + 1);
                ventas[i][j] = teclado.nextDouble();
            }
        }
        
    }
}
