// Búsqueda de un valor en un arreglo
// Dado un arreglo de números generado automaticamente, el usuario ingresa un valor y el programa debe indicar si dicho valor existe o no dentro del arreglo.

import java.util.Scanner;
import java.util.Random;

public class BuscarEnArreglo {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        int[] numeros = new int[10];
        boolean encontrado = false;

        // Generar números automáticos
        System.out.println("Arreglo generado:");
        for (int i = 0; i < 10; i++) {
            numeros[i] = aleatorio.nextInt(20) + 1; // Números entre 1 y 20
            System.out.print(numeros[i] + " ");
        }

        System.out.println();

        // Pedir número a buscar
        System.out.print("Ingrese el número que desea buscar: ");
        int buscar = teclado.nextInt();

        // Buscar en el arreglo
        for (int i = 0; i < 10; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
                break;
            }
        }

        // Mostrar resultado
        if (encontrado) {
            System.out.println("El número SI está en el arreglo.");
        } else {
            System.out.println("El número NO está en el arreglo.");
        }

        teclado.close();
    }
}
