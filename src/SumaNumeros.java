// Suma de números
// Diseñar un algoritmo que sume los primeros N números naturales, donde N es ingresado por el usuario.

import java.util.Scanner;

public class SumaNumeros {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int N;
        int suma = 0;

        System.out.print("Ingrese un número N: ");
        N = teclado.nextInt();

        for (int i = 1; i <= N; i++) {
            suma = suma + i;
        }

        System.out.println("La suma de los primeros " + N + " números naturales es: " + suma);

        teclado.close();
    }
}
