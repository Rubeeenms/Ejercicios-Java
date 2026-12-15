/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepasoExamen;

import java.util.Scanner;

/**
 *
 * @author mañana
 */
public class RepasoExamen {

    public static void main(String[] args) {

        /*
        Bloque 5: Arrays de una dimensión 
        22. Crea un array con las edades de 8 amigos (las que quieras). Muestra la edad del mayor, la del menor y cuántos son mayores de edad.
         */
        Scanner teclado = new Scanner(System.in);
        int[] edad = new int[8];
        // llenar el array
        for (int i = 0; i < 8; i++) {
            System.out.println("Introduce la edad del amigo numero " + (1 + i) + ": ");
            edad[i] = teclado.nextInt();
        }
        
        
        
        // imprimir las edades
        System.out.println("Edades introducidas:");
        for (int i = 0; i < edad.length; i++) {
            System.out.println("Amigo " + (i + 1) + ": " + edad[i]);
        }

    }
}
