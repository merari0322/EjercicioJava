// Tabla de multiplicar
// El usuario ingresa un número y el programa muestra su tabla de multiplicar del 1 al 10.

import java.util.Scanner;

public class TablaMultiplicar {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        System.out.print("Ingrese un número: ");
        numero = teclado.nextInt();

        System.out.println("Tabla de multiplicar del " + numero);

        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        teclado.close();
    }
}
