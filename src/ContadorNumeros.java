// Contador de positivos y negativos
// El programa debe pedir números hasta que el usuario ingrese 0.
// Al final, debe mostrar cuántos números fueron positivos y cuántos fueron negativos.

import java.util.Scanner;

public class ContadorNumeros {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int positivos = 0;
        int negativos = 0;

        System.out.println("Ingrese números (0 para terminar):");

        numero = teclado.nextInt();

        while (numero != 0) {

            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            }

            numero = teclado.nextInt();
        }

        System.out.println("Cantidad de positivos: " + positivos);
        System.out.println("Cantidad de negativos: " + negativos);

        teclado.close();
    }
}
