/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arrays;

import java.util.Scanner;
import java.util.Random;
import javax.sound.midi.Soundbank;

/**
 *
 * @author marti
 */
public class Arrays {

    public static void main(String[] args) throws InterruptedException {

        //--------------------Ejercicio 1 (7.4.1)--------------------\\
/*        
        Define un array de 12 números enteros con nombre "num" y asigna los valores 
        según la tabla que se muestra a continuación.Muestra el contenido de todos 
        los elementos del array. ¿Qué sucede con los valores de los elementos que no
        han sido inicializados ?
         */
 /*    
        int[] num = new int[12];
        
        num [0] = 39;
        num [1] = -2;
        num [4] = 0;
        num [6] = 14;
        num [8] = 5;
        num [9] = 120;
        
        System.out.println("Elementos del Array: " + num[0] + " " + num[1] + " "  + num[2] + " "  + num[3] + " "  + num[4] + " "  + num[5] + " "  + num[6] + " "  + num[7] + " "  + num[8] + " "  + num[9] + " "  + num[10] + " "  + num[11]);
         */
        //--------------------Ejercicio 2 (7.4.1)--------------------\\
/*        
        Define un array de 10 caracteres con nombre simbolo y asigna valores a los
        elementos según la tabla que se muestra a continuación. Muestra el contenido
        de todos los elementos del array. ¿Qué sucede con los valores de los elementos
        que no han sido inicializados?
         */
 /*
        char[] simbolo = new char[10];
        
        simbolo [0] = 'a';
        simbolo [1] = 'x';
        simbolo [4] = '@';
        simbolo [6] = ' ';
        simbolo [7] = '+';
        simbolo [8] = 'Q';

        System.out.println("Elementos del Array: " + simbolo[0] + " " + simbolo[1] + " "  + simbolo[2] + " "  + simbolo[3] + " "  + simbolo[4] + " "  + simbolo[5] + " "  + simbolo[6] + " "  + simbolo[7] + " "  + simbolo[8] + " "  + simbolo[9]);
         */
        //--------------------Ejercicio 3 (7.4.1)--------------------\\
/*        
        Escribe un programa que lea 10 números por teclado y que luego los muestre
        en orden inverso, es decir, el primero que se introduce es el último en
        mostrarse y viceversa.
         */
 /*
        Scanner teclado = new Scanner(System.in);

        double[] num = new double[10];

        System.out.println("Dime uno a uno los numeros: ");

        for (int i = 0; i < 10; i++) {
            System.out.println("Numero " + (i + 1) + ":");
            num[i] = teclado.nextDouble();
        }

        System.out.println("Los numeros en orden inverso son:");

        for (int k = 9; k >= 0; k--) {
            System.out.println(num[k]);
        }
         */
        //--------------------Ejercicio 4 (7.4.1)--------------------\\
/*        
        Define tres arrays de 20 números enteros cada una, con nombres numero,
        cuadrado y cubo. Carga el array numero con valores aleatorios entre 0 y 100. En el
        array cuadrado se deben almacenar los cuadrados de los valores que hay en el
        array numero. En el array cubo se deben almacenar los cubos de los valores que
        hay en numero. A continuación, muestra el contenido de los tres arrays dispuesto
        en tres columnas..
         */
 /*
        int[] numero = new int[20];
        int[] cuadrado = new int[20];
        int[] cubo = new int[20];

        for (int i = 0; i < 20; i++) {
            numero[i] = (int) (Math.random() * 101);             //  nº entre 0 y 100
            cuadrado[i] = numero[i] * numero[i];                   //  cuadrado
            cubo[i] = numero[i] * numero[i] * numero[i];        // cubo
        }

        System.out.println("Numero\tCuadrado\tCubo");
        for (int i = 0; i < 20; i++) {
            System.out.println(numero[i] + "\t" + cuadrado[i] + "\t\t" + cubo[i]);
        }
         */
        //--------------------Ejercicio 5 (7.4.1)--------------------\\
/*        
        Escribe un programa que pida 10 números por teclado y que luego muestre
        los números introducidos junto con las palabras “máximo” y “mínimo” al lado
        del máximo y del mínimo respectivamente.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[10];

        // bucle para los 10 numeros
        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        // bucle para maximo y minimo
        int max = numeros[0];
        int min = numeros[0];
        for (int i = 1; i < 10; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
            if (numeros[i] < min) {
                min = numeros[i];
            }
        }

        // bucle de sout
        System.out.println("\nNumeros introducidos:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i]);
            if (numeros[i] == max) {
                System.out.print("  maximo");
            }
            if (numeros[i] == min) {
                System.out.print("  minimo");
            }
            System.out.println();
        }
         */
        //--------------------Ejercicio 6 (7.4.1)--------------------\\
/*        
        Escribe un programa que lea 15 números por teclado y que los almacene en un
        array. Rota los elementos de ese array, es decir, el elemento de la posición 0
        debe pasar a la posición 1, el de la 1 a la 2, etc. El número que se encuentra en
        la última posición debe pasar a la posición 0. Finalmente, muestra el contenido
        del array.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[15];

        // bucle para los 15 nº
        for (int i = 0; i < 15; i++) {
            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        // bucle para adelantar los numeros una posicion
        int ultimo = numeros[15 - 1];               // guardar el último
        for (int i = 15 - 1; i > 0; i--) {
            numeros[i] = numeros[i - 1];            // cada uno toma el valor del anterior
        }
        numeros[0] = ultimo;                           // el último pasa a la posición 0

        // bucle de sout
        System.out.println("Rotado:");
        for (int i = 0; i < 15; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();        
         */
        //--------------------Ejercicio 7 (7.4.1)--------------------\\
/*        
        Escribe un programa que genere 100 números aleatorios del 0 al 20 y que los
        muestre por pantalla separados por espacios. El programa pedirá entonces
        por teclado dos valores y a continuación cambiará todas las ocurrencias del
        primer valor por el segundo en la lista generada anteriormente. Los números
        que se han cambiado deben aparecer entrecomillados..
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[100];
        boolean[] cambiado = new boolean[100];   // por defecto todo false

        // bucle para los 100 nº random del 0 al 20
        for (int i = 0; i < 100; i++) {
            numeros[i] = (int) (Math.random() * 21);
        }

        // bucle de sout
        System.out.println("Lista generada:");
        for (int i = 0; i < 100; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // bucle para pedir los valores
        System.out.print("\nValor a buscar: ");
        int buscar = teclado.nextInt();
        System.out.print("Valor por el que sustituir: ");
        int nuevo = teclado.nextInt();

        // bucle para sustituirlos
        for (int i = 0; i < 100; i++) {
            if (numeros[i] == buscar) {
                numeros[i] = nuevo;
                cambiado[i] = true;
            }
        }

        // bucle de sout
        System.out.println("\nLista modificada:");
        for (int i = 0; i < 100; i++) {
            if (cambiado[i]) {
                System.out.print("\"" + numeros[i] + "\" ");
            } else {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
         */
        //--------------------Ejercicio 8 (7.4.1)--------------------\\
/*        
        Realiza un programa que pida la temperatura media que ha hecho en cada mes
        de un determinado año y que muestre a continuación un diagrama de barras
        horizontales con esos datos. Las barras del diagrama se pueden dibujar a base
        de asteriscos o cualquier otro carácter.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        int[] temperatura = new int[12];

// 1. Leer las temperaturas
        for (int i = 0; i < 12; i++) {
            System.out.print("Temperatura media de " + meses[i] + ": ");
            temperatura[i] = teclado.nextInt();
        }

// 2. Dibujar el diagrama de barras horizontales
        System.out.println("Temperaturas medias:");
        for (int i = 0; i < 12; i++) {
            System.out.printf("%-12s\t", meses[i]);
            for (int j = 0; j < temperatura[i]; j++) {
                System.out.print("*");
            }
            System.out.println(" " + temperatura[i]);
        }
         */
        //--------------------Ejercicio 9 (7.4.1)--------------------\\
/*        
        Realiza un programa que pida 8 números enteros y que luego muestre esos
        números junto con la palabra “par” o “impar” según proceda.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] num = new int[8];

        // bucle para los 8 nº
        for (int i = 0; i < 8; i++) {
            System.out.print("Introduce el numero " + (i + 1) + ": ");
            num[i] = teclado.nextInt();
        }

        // bucle de sout
        System.out.println("\nNumeros introducidos:");
        for (int i = 0; i < 8; i++) {
            if (num[i] % 2 == 0) {
                System.out.println(num[i] + "  par");
            } else {
                System.out.println(num[i] + "  impar");
            }
        }       
         */
        //--------------------Ejercicio 10 (7.4.1)--------------------\\
/*        
        Escribe un programa que genere 20 números enteros aleatorios entre 0 y 100
        y que los almacene en un array. El programa debe ser capaz de pasar todos
        los números pares a las primeras posiciones del array (del 0 en adelante) y
        todos los números impares a las celdas restantes. Utiliza arrays auxiliares si
        es necesario.
         */
 /*
        int[] num = new int[20];

    // rellenar con numeros entre 0 y 100
    for (int i = 0; i < 20; i++) {
        num[i] = (int) (Math.random() * 101);
    }

    // mostrar el array original
    System.out.println("Original:");
    for (int i = 0; i < 20; i++) {
        System.out.print(num[i] + " ");
    }

    // array auxiliar
    int[] aux = new int[20];
    int k = 0;   // siguiente posición libre del auxiliar

    // 1º pasada copiar los pares
    for (int i = 0; i < 20; i++) {
        if (num[i] % 2 == 0) {
            aux[k] = num[i];
            k++;
        }
    }

    // 2º pasada: copiar los impares
    for (int i = 0; i < 20; i++) {
        if (num[i] % 2 != 0) {
            aux[k] = num[i];
            k++;
        }
    }

    // pasar el resultado al array original
    for (int i = 0; i < 20; i++) {
        num[i] = aux[i];
    }

    // mostrar el array reordenado
    System.out.println("\n\nPares primero, impares después:");
    for (int i = 0; i < 20; i++) {
        System.out.print(num[i] + " ");
    }
    System.out.println();         */
        //--------------------Ejercicio 11 (7.4.1)--------------------\\
/*        
        Realiza un programa que pida 10 números por teclado y que los almacene en
        un array. A continuación se mostrará el contenido de ese array junto al índice
        (0 – 9) utilizando para ello una tabla. Seguidamente el programa pasará los
        primos a las primeras posiciones, desplazando el resto de números (los que
        no son primos) de tal forma que no se pierda ninguno. Al final se debe mostrar
        el array resultante.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] num = new int[10];
        
        // bucle para los 10 nº
        System.out.println("Dime diez numeros enteros");
        for (int i = 0; i < 10; i++) {
            System.out.println("Numero " + (i + 1 + ":"));
            num[i] = teclado.nextInt();
        }
        
        // bucle para el "indice"
        System.out.print("Indice");
        for (int i = 0; i < 10; i++) {
            System.out.print("\t" + i);
        }
        System.out.println();
        // bucle para el "valor" sin ordenar por los primos
        System.out.print("Valor");
        for (int i = 0; i < 10; i++) {
            System.out.print("\t" + num[i]);
        }
        System.out.println();
        
        // bucle para ordenar los primos
        System.out.println("Ordenados");
        int[] ordenado = new int[10];
        int inicio = 0;
        int fin = 9;

        for (int i = 0; i < 10; i++) {
            boolean primo = num[i] > 1;

            for (int j = 2; j < num[i]; j++) {
                if (num[i] % j == 0) {
                    primo = false;
                }
            }

            if (primo) {
                ordenado[inicio] = num[i];
                inicio++;
            } else {
                ordenado[fin] = num[i];
                fin--;
            }
        }
        System.out.print("Indice");
        for (int i = 0; i < 10; i++) {
            System.out.print("\t" + i);
        }
        System.out.println();

        System.out.print("Valor");
        for (int i = 0; i < 10; i++) {
            System.out.print("\t" + ordenado[i]);
        }
        System.out.println(" ");
         */
        //--------------------Ejercicio 12 (7.4.1)--------------------\\
/*        
        Realiza un programa que pida 10 números por teclado y que los almacene en
        un array. A continuación se mostrará el contenido de ese array junto al índice
        (0 – 9). Seguidamente el programa pedirá dos posiciones a las que llamaremos
        “inicial” y “final”. Se debe comprobar que inicial es menor que final y que
        ambos números están entre 0 y 9. El programa deberá colocar el número de
        la posición inicial en la posición final, rotando el resto de números para que no
        se pierda ninguno. Al final se debe mostrar el array resultante.
        Por ejemplo, para inicial = 3 y final = 7:        
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] num = new int[10];

         // bucle para los 10 nº
        System.out.println("Dime diez numeros enteros");
        for (int i = 0; i < 10; i++) {
            System.out.println("Numero " + (i + 1 + ":"));
            num[i] = teclado.nextInt();

            if (num[i] < 0) {
                System.out.println("Introduce un numero positivo");
            }
        }
        // bucle para el "indice"
        System.out.print("Indice");
        for (int i = 0; i < 10; i++) {
            System.out.print("\t" + i);
        }
        System.out.println();
        // bucle para el "valor" sin ordenar por los primos
        System.out.print("Valor");
        for (int i = 0; i < 10; i++) {
            System.out.print("\t" + num[i]);
        }
        System.out.println();
         */
        //--------------------Ejercicio 13 (7.4.1)--------------------\\
/*        
        Escribe un programa que rellene un array de 100 elementos con números ente-
        ros aleatorios comprendidos entre 0 y 500 (ambos incluidos). A continuación
        el programa mostrará el array y preguntará si el usuario quiere destacar el
        máximo o el mínimo. Seguidamente se volverá a mostrar el array escribiendo
        el número destacado entre dobles asteriscos.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[100];

        // rellenar el array con enteros aleatorios entre 0 y 500
        for (int i = 0; i < 100; i++) {
            numeros[i] = (int) (Math.random() * 501);
        }

        // Mostrar el array
        for (int i = 0; i < 100; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        // calcular max y min
        int max = numeros[0];
        int min = numeros[0];
        for (int i = 1; i < 100; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
            if (numeros[i] < min) {
                min = numeros[i];
            }
        }

        // sout min o max
        int opcion;
        do {
            System.out.print("1 - minimo, 2 - maximo: ");
            opcion = teclado.nextInt();
        } while (opcion != 1 && opcion != 2);

        int destacado;
        if (opcion == 1) {
            destacado = min;
        } else {
            destacado = max;
        }

        // destacar el seleccionado
        for (int i = 0; i < 100; i++) {
            if (numeros[i] == destacado) {
                System.out.print("**" + numeros[i] + "** ");
            } else {
                System.out.print(numeros[i] + " ");
            }
        }
         */
        //--------------------Ejercicio 14 (7.4.1)--------------------\\                                                               
/*        
        Escribe un programa que pida 8 palabras y las almacene en un array. A
        continuación, las palabras correspondientes a colores se deben almacenar al
        comienzo y las que no son colores a continuación. Puedes utilizar tantos arrays
        auxiliares como quieras. Los colores que conoce el programa deben estar en
        otro array y son los siguientes: verde, rojo, azul, amarillo, naranja, rosa, negro,
        blanco y morado..
         */
 /*
         */
        //--------------------Ejercicio 15 (7.4.1)--------------------\\                                                               .
/*        
        Un restaurante nos ha encargado una aplicación para colocar a los clientes en
        sus mesas. En una mesa se pueden sentar de 0 (mesa vacía) a 4 comensales
        (mesa llena). Cuando llega un cliente se le pregunta cuántos son. De momento
        el programa no está preparado para colocar a grupos mayores a 4, por tanto,
        si un cliente dice por ejemplo que son un grupo de 6, el programa dará el
        mensaje “Lo siento, no admitimos grupos de 6, haga grupos de 4
        personas como máximo e intente de nuevo”. Para el grupo que llega,
        se busca siempre la primera mesa libre (con 0 personas). Si no quedan mesas
        libres, se busca donde haya un hueco para todo el grupo, por ejemplo si el
        grupo es de dos personas, se podrá colocar donde haya una o dos personas.
        Inicialmente, las mesas se cargan con valores aleatorios entre 0 y 4. Cada
        vez que se sientan nuevos clientes se debe mostrar el estado de las mesas.
        Los grupos no se pueden romper aunque haya huecos sueltos suficientes. El
        funcionamiento del programa se ilustra a continuación:
         */
 /*
         Scanner teclado = new Scanner(System.in);
        int[] ocupacion = new int[10];
 
        // llenar las mesas de  0 - 4 personas
        for (int i = 0; i < 10; i++) {
            ocupacion[i] = (int) (Math.random() * 5);
        }
 
        // mesas principio
        System.out.print("Mesa n\t\t");
        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + "\t");
        }
        System.out.print("\nOcupacion\t");
        for (int i = 0; i < 10; i++) {
            System.out.print(ocupacion[i] + "\t");
        }
        System.out.println();
 
        System.out.println("Cuantos sois? (Introduzca -1 para salir del programa): ");
        int grupo = teclado.nextInt();
 
        while (grupo != -1) {
 
            if (grupo < 1 || grupo > 4) {
                if (grupo > 4) {
                    System.out.println("Lo siento, no admitimos grupos de " + grupo
                            + ", haga grupos de 4 personas como maximo e intente de nuevo.");
                } else {
                    System.out.println("Numero de personas no valido. Intente de nuevo.");
                }
            } else {
                int mesa = -1;                                       // pa controlar si ha encontrado mesa o no
                boolean compartida = false;                // pa controlar si hay que compartir mesa
 
                // buscar la primera mesa con 0 
                for (int i = 0; i < 10; i++) {
                    if (mesa == -1 && ocupacion[i] == 0) {
                        mesa = i;
                    }
                }
 
                // si no hay mesa con 0 persona buscar la primera pa todos
                if (mesa == -1) {
                    for (int i = 0; i < 10; i++) {
                        if (mesa == -1 && ocupacion[i] + grupo <= 4) {
                            mesa = i;
                            compartida = true;
                        }
                    }
                }
 
                if (mesa == -1) {
                    System.out.println("Lo siento, en estos momentos no queda sitio.");
                } else {
                    ocupacion[mesa] = ocupacion[mesa] + grupo;
                    if (compartida) {
                        System.out.println("Tendran que compartir mesa. Por favor, sientense en la mesa numero "
                                + (mesa + 1) + ".");
                    } else {
                        System.out.println("Por favor, sientense en la mesa numero " + (mesa + 1) + ".");
                    }
                }
 
                // actualizar mesas
                System.out.print("\nMesa n\t\t");
                for (int i = 0; i < 10; i++) {
                    System.out.print((i + 1) + "\t");
                }
                System.out.print("\nOcupacion\t");
                for (int i = 0; i < 10; i++) {
                    System.out.print(ocupacion[i] + "\t");
                }
                System.out.println();
            }
 
            System.out.print("\nCuantos sois? (Introduzca -1 para salir del programa): ");
            grupo = teclado.nextInt();
        }
         */
        //--------------------Ejercicio 16 (7.4.1)--------------------\\                                                               .
/*      
        Escribe un programa que rellene un array de 20 elementos con números ente-
        ros aleatorios comprendidos entre 0 y 400 (ambos incluidos). A continuación
        el programa mostrará el array y preguntará si el usuario quiere resaltar los
        múltiplos de 5 o los múltiplos de 7. Seguidamente se volverá a mostrar el
        array escribiendo los números que se quieren resaltar entre corchetes.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        int[] num = new int[20];

        // bucle para los 20 nº del 0-400
        for (int i = 0; i < 20; i++) {
            num[i] = (int) (Math.random() * 401);
        }

        // mostrar el array
        for (int i = 0; i < 20; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();

        // sout que calcular, multiplos de 5 o 7
        int opcion;
        do {
            System.out.print("1 - los multiplos de 5, 2 - los multiplos de 7: ");
            opcion = teclado.nextInt();
        } while (opcion != 1 && opcion != 2);

        //calcular multiplos de 5 y 7
        int divisor;
        if (opcion == 1) {
            divisor = 5;
        } else {
            divisor = 7;
        }

        // mostrar el array resaltando los múltiplos entre corchetes
        for (int i = 0; i < 20; i++) {
            if (num[i] % divisor == 0) {
                System.out.print("[" + num[i] + "] ");
            } else {
                System.out.print(num[i] + " ");
            }
        }
         */
 /* -----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------*/
        //--------------------Ejercicio 1 (7.4.2)--------------------\\                                                               .
/*      
        Define un array de números enteros de 3 filas por 6 columnas con nombre num
        y asigna los valores según la siguiente tabla. Muestra el contenido de todos
        los elementos del array dispuestos en forma de tabla como se muestra en la
        figura.
         */
 /*
        int[][] num = {
            {0, 30, 2, 0, 0, 5},
            {75, 0, 0, 0, 0, 0},
            {0, 0, -2, 9, 0, 11}
        };

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                System.out.print(num[i][j] + "\t");
            }
            System.out.println();
        }
         */
        //--------------------Ejercicio 2 (7.4.2)--------------------\\                                                               .
/*      
        Escribe un programa que pida 20 números enteros. Estos números se deben
        introducir en un array de 4 filas por 5 columnas. El programa mostrará las
        sumas parciales de filas y columnas igual que si de una hoja de cálculo se
        tratara. La suma total debe aparecer en la esquina inferior derecha.
         */
 /*
         Scanner teclado = new Scanner(System.in);
        int[][] num = new int[5][6];
        
        // pedir numeros para rellenar el array
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Introduce el valor de la fila " + i + ", columna " + j + ": ");
                num[i][j] = teclado.nextInt();
            }
        }

        // sumas
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                num[i][5] += num[i][j];   // suma de la fila i (última columna)
                num[4][j] += num[i][j];   // suma de la columna j (última fila)
                num[4][5] += num[i][j];   // suma total (esquina inferior derecha)
            }
        }

        // 3. sout tabla
        System.out.println("\nTabla con sumas parciales:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(num[i][j] + "\t");
            }
            System.out.println();
        }
         */
        //--------------------Ejercicio 3 (7.4.2)--------------------\\                                                               .
/*      
        Modifica el programa anterior de tal forma que los números que se introducen
        en el array se generen de forma aleatoria (valores entre 100 y 999)..
         */
 /*
        int[][] num = new int[5][6];
        
        // pedir numeros para rellenar el array
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Introduce el valor de la fila " + i + ", columna " + j + ": ");
                num[i][j] = (int) (Math.random() * 900) + 100;
            }
        }

        // sumas
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                num[i][5] += num[i][j];   // suma de la fila i (última columna)
                num[4][j] += num[i][j];   // suma de la columna j (última fila)
                num[4][5] += num[i][j];   // suma total (esquina inferior derecha)
            }
        }

        // 3. sout tabla
        System.out.println("\nTabla con sumas parciales:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(num[i][j] + "\t");
            }
            System.out.println();
        }
         */
        //--------------------Ejercicio 4 (7.4.2)--------------------\\                                                               .
/*      
        Modifica el programa anterior de tal forma que las sumas parciales y la suma
        total aparezcan en la pantalla con un pequeño retardo, dando la impresión de
        que el ordenador se queda “pensando” antes de mostrar los números..
         */
 /*
        int[][] num = new int[5][6];

    // rellenar con números aleatorios entre 100 y 999
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            num[i][j] = (int) (Math.random() * 900) + 100;
        }
    }

    // sumas
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            num[i][5] += num[i][j];   // suma de la fila i
            num[4][j] += num[i][j];   // suma de la columna j
            num[4][5] += num[i][j];   // suma total
        }
    }

    // sout tabla con retardo
    System.out.println("Tabla con sumas parciales:");
    for (int i = 0; i < 5; i++) {
        for (int j = 0; j < 6; j++) {
            if (i == 4 || j == 5) {
                Thread.sleep(350);   // pausa de 0,35 segundos antes de cada suma
            }
            System.out.print(num[i][j] + "\t");
        }
        System.out.println();
    }
         */
        //--------------------Ejercicio 5 (7.4.2)--------------------\\                                                               .
        /*      
        Realiza un programa que rellene un array de 6 filas por 10 columnas con
        números enteros positivos comprendidos entre 0 y 1000 (ambos incluidos).
        A continuación, el programa deberá dar la posición tanto del máximo como
        del mínimo..
         */
 /*
        int[][] num = new int[6][10];

    // rellenar con números entre 0 y 1000 (ambos incluidos)
    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 10; j++) {
            num[i][j] = (int) (Math.random() * 1001);
        }
    }

    // mostrar la tabla
    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 10; j++) {
            System.out.print(num[i][j] + "\t");
        }
        System.out.println();
    }

    // buscar máximo y mínimo con su posición
    int max = num[0][0];
    int min = num[0][0];
    int filaMax = 0, colMax = 0;
    int filaMin = 0, colMin = 0;

    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 10; j++) {
            if (num[i][j] > max) {
                max = num[i][j];
                filaMax = i;
                colMax = j;
            }
            if (num[i][j] < min) {
                min = num[i][j];
                filaMin = i;
                colMin = j;
            }
        }
    }

    System.out.println("Maximo: " + max + " en la fila " + filaMax + ", columna " + colMax);
    System.out.println("Minimo: " + min + " en la fila " + filaMin + ", columna " + colMin);
} 
         */
        //--------------------Ejercicio 6 (7.4.2)--------------------\\                                                               .xxxxxx
/*      
        Modifica el programa anterior de tal forma que no se repita ningún número en
        el array.
         */
 /*
        int[][] num = new int[6][10];

    // rellenar sin repetir números
    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 10; j++) {

            int nuevo;
            boolean repetido;

            do {
                nuevo = (int) (Math.random() * 1001);
                repetido = false;

                // buscar si ya está en las casillas rellenadas
                for (int a = 0; a < 6; a++) {
                    for (int b = 0; b < 10; b++) {
                        if (num[a][b] == nuevo) {
                            repetido = true;
                        }
                    }
                }
            } while (repetido);

            num[i][j] = nuevo;
        }
    }

    // mostrar la tabla
    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 10; j++) {
            System.out.print(num[i][j] + "\t");
        }
        System.out.println();
    }

    // buscar máximo y mínimo con su posición
    int max = num[0][0];
    int min = num[0][0];
    int filaMax = 0, colMax = 0;
    int filaMin = 0, colMin = 0;

    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 10; j++) {
            if (num[i][j] > max) {
                max = num[i][j];
                filaMax = i;
                colMax = j;
            }
            if (num[i][j] < min) {
                min = num[i][j];
                filaMin = i;
                colMin = j;
            }
        }
    }

    System.out.println("\nMáximo: " + max + " en la fila " + filaMax + ", columna " + colMax);
    System.out.println("Mínimo: " + min + " en la fila " + filaMin + ", columna " + colMin);
         */
        //--------------------Ejercicio 7 (7.4.2)--------------------\\                                                               .
/*      
        Mejora el juego “Busca el tesoro” de tal forma que si hay una mina a una casilla
        de distancia, el programa avise diciendo ¡Cuidado! ¡Hay una mina cerca!.
         */
// esta en el proyecto prueba :)
        //--------------------Ejercicio 8 (7.4.2)--------------------\\                                                               .
/*      
        Escribe un programa que, dada una posición en un tablero de ajedrez, nos diga
        a qué casillas podría saltar un alfil que se encuentra en esa posición. Como se
        indica en la figura, el alfil se mueve siempre en diagonal. El tablero cuenta con
        64 casillas. Las columnas se indican con las letras de la “a” a la “h” y las filas
        se indican del 1 al 8.
         */
 /*
Scanner teclado = new Scanner(System.in);
String[] letras = {"a", "b", "c", "d", "e", "f", "g", "h"};
    String[][] tablero = new String[8][8];
 
    // Rellena el tablero con el nombre de cada casilla
    for (int fila = 0; fila < 8; fila++) {
      for (int columna = 0; columna < 8; columna++) {
        tablero[fila][columna] = letras[columna] + (fila + 1);
      }
    }
 
    int filaAlfil = 0;
    int columnaAlfil = 0;
    boolean encontrada = false;
 
    do {
      System.out.print("Introduzca la posición del alfil: ");
      String posicion = teclado.nextLine();
 
      for (int fila = 0; fila < 8; fila++) {
        for (int columna = 0; columna < 8; columna++) {
          if (tablero[fila][columna].equals(posicion)) {
            filaAlfil = fila;
            columnaAlfil = columna;
            encontrada = true;
          }
        }
      }
 
      if (!encontrada) {
        System.out.println("Posición no válida.");
      }
    } while (!encontrada);
 
    System.out.println("El alfil puede moverse a las siguientes posiciones:");
 
    for (int fila = 0; fila < 8; fila++) {
      for (int columna = 0; columna < 8; columna++) {
        int difFilas = fila - filaAlfil;
        int difColumnas = columna - columnaAlfil;
 
        // En diagonal: las diferencias son iguales o de signo contrario
        if (((difFilas == difColumnas) || (difFilas == -difColumnas)) && (difFilas != 0)) {
          System.out.print(tablero[fila][columna] + " ");
        }
      }
    }
    System.out.println();
         */
        //--------------------Ejercicio 9 (7.4.2)--------------------\\                                                               .
/*      
        Realiza un programa que sea capaz de rotar todos los elementos de una
        matriz cuadrada una posición en el sentido de las agujas del reloj. La matriz
        debe tener 12 filas por 12 columnas y debe contener números generados al
        azar entre 0 y 100. Se debe mostrar tanto la matriz original como la matriz
        resultado, ambas con los números convenientemente alineados..       
         */
/*
        final int N = 12;
        int[][] original = new int[N][N];
        int[][] rotada = new int[N][N];

        int fila, columna, capa;

        // Rellenamos la matriz con números aleatorios entre 0 y 100 (ambos incluidos)
        for (fila = 0; fila < N; fila++) {
            for (columna = 0; columna < N; columna++) {
                original[fila][columna] = (int) (Math.random() * 101);
            }
        }

        for (capa = 0; capa < N / 2; capa++) {

            int primero = capa;       // primera fila/columna de la capa
            int ultimo = N - 1 - capa; // última fila/columna de la capa

            for (columna = primero; columna < ultimo; columna++) {
                rotada[primero][columna + 1] = original[primero][columna];
            }

            for (fila = primero; fila < ultimo; fila++) {
                rotada[fila + 1][ultimo] = original[fila][ultimo];
            }

            for (columna = ultimo; columna > primero; columna--) {
                rotada[ultimo][columna - 1] = original[ultimo][columna];
            }

            for (fila = ultimo; fila > primero; fila--) {
                rotada[fila - 1][primero] = original[fila][primero];
            }
        }

        // matriz original
        System.out.println("Matriz original:");
        System.out.println();
        for (fila = 0; fila < N; fila++) {
            for (columna = 0; columna < N; columna++) {
                System.out.printf("%4d", original[fila][columna]);
            }
            System.out.println();
        }

        // matriz rotada
        System.out.println();
        System.out.println("Matriz rotada una posicion en el sentido de las agujas del reloj:");
        System.out.println();
        for (fila = 0; fila < N; fila++) {
            for (columna = 0; columna < N; columna++) {
                System.out.printf("%4d", rotada[fila][columna]);
            }
            System.out.println();
        }
*/
        //--------------------Ejercicio 10 (7.4.2)--------------------\\                                                               .
/*      
        Realiza el juego de las tres en raya.
         */
 /*
        Scanner teclado = new Scanner(System.in);
        char[][] num = new char[3][3];

// PASO 1: rellenar el tablero con '_'
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                num[i][j] = '_';
            }
        }

        System.out.println("(G U I A) El tablero se distribuye asi usando numeros");
        System.out.println("1\t2\t3");
        System.out.println("4\t5\t6");
        System.out.println("7\t8\t9");
        System.out.println();

        char turno = 'X';
        int jugadas = 0;
        boolean hayGanador = false;

// PASO 4: repetir turnos hasta que alguien gane o se llene el tablero
        while (!hayGanador && jugadas < 9) {

            System.out.print("(" + turno + ") Turno Jugador " + (turno == 'X' ? 1 : 2)
                    + ", elige una casilla (usa la guia de arriba): ");
            int posicion = teclado.nextInt();

            // PASO 6: validar la jugada
            if (posicion < 1 || posicion > 9) {
                System.out.println("Posición no válida. Usa un numero del 1 al 9.");
            } else {
                int fila = (posicion - 1) / 3;
                int columna = (posicion - 1) % 3;

                if (num[fila][columna] != '_') {
                    System.out.println("Esa casilla ya esta ocupada.");
                } else {

                    // PASO 2: guardar la jugada
                    num[fila][columna] = turno;
                    jugadas++;

                    // PASO 3: dibujar el tablero desde el array
                    System.out.println();
                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            System.out.print(num[i][j] + "\t");
                        }
                        System.out.println();
                    }
                    System.out.println();

                    // PASO 7: comprobar si ha ganado
                    for (int k = 0; k < 3; k++) {
                        if (num[k][0] == turno && num[k][1] == turno && num[k][2] == turno) {
                            hayGanador = true;   // fila k
                        }
                        if (num[0][k] == turno && num[1][k] == turno && num[2][k] == turno) {
                            hayGanador = true;   // columna k
                        }
                    }
                    if (num[0][0] == turno && num[1][1] == turno && num[2][2] == turno) {
                        hayGanador = true;       // diagonal \
                    }
                    if (num[0][2] == turno && num[1][1] == turno && num[2][0] == turno) {
                        hayGanador = true;       // diagonal /
                    }

                    // PASO 5: cambiar de jugador (solo si nadie ha ganado)
                    if (!hayGanador) {
                        if (turno == 'X') {
                            turno = 'O';
                        } else {
                            turno = 'X';
                        }
                    }
                }
            }
        }

// resultado final
        if (hayGanador) {
            System.out.println("¡Ha ganado el Jugador " + (turno == 'X' ? 1 : 2) + " (" + turno + ")!");
        } else {
            System.out.println("Empate.");
        }
         */
    }
}
