// Promedio de un arreglo
// Diseñar un algoritmo que almacene 10 números en un arreglo y calcule el promedio, el número mayor y el menor.

import java.util.Scanner;

public class PromedioArreglo {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];
        int suma = 0;
        int mayor;
        int menor;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        mayor = numeros[0];
        menor = numeros[0];
        
        for (int i = 0; i < 10; i++) {
            suma = suma + numeros[i];

            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        double promedio = (double) suma / 10;

        System.out.println("El promedio es: " + promedio);
        System.out.println("El número mayor es: " + mayor);
        System.out.println("El número menor es: " + menor);

        teclado.close();
    }
}
