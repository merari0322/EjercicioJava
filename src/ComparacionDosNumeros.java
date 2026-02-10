// Comparación de dos números
// Diseñar un algoritmo que lea dos números enteros e indique si el primer número es mayor, si el segundo es mayor o si ambos son iguales.

import java.util.Scanner;

public class ComparacionDosNumeros {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numero1;
        double numero2;
        String mensaje;

        System.out.print("Ingrese el primer numero: ");
        numero1 = teclado.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        numero2 = teclado.nextDouble();

        if (numero1 > numero2) {
            mensaje = "El primer numero es mayor que el segundo";
        } else if (numero1 < numero2) {
            mensaje = "El segundo numero es mayor que el primero";
        } else {
            mensaje = "Los dos numeros son iguales";
        }

        System.out.println(mensaje);

        teclado.close();
    }
}
