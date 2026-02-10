
// Mayor de tres números
// Diseñar un algoritmo que lea tres números distintos y muestre cuál es el mayor.

import java.util.Scanner;

public class Mayor3Numeros {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numero1;
        double numero2;
        double numero3;
        double mayor;

        System.out.print("Ingrese el primer numero: ");
        numero1 = teclado.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        numero2 = teclado.nextDouble();

        System.out.print("Ingrese el tercer numero: ");
        numero3 = teclado.nextDouble();

        if (numero1 > numero2) {
            if (numero1 > numero3) {
                mayor = numero1;
            } else {
                mayor = numero3;
            }
        } else {
            if (numero2 > numero3) {
                mayor = numero2;
            } else {
                mayor = numero3;
            }
        }

        System.out.println("El mayor es: " + mayor);

        teclado.close();
    }
    
}
