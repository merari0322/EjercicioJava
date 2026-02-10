// Descuento en una compra
// Si el monto de una compra es mayor a 100, se aplica un 10% de descuento.
// El algoritmo debe mostrar el total a pagar.

import java.util.Scanner;

public class Descuento {
        public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double monto;
        double descuento;
        double total;

        System.out.print("Ingrese el monto de la compra: ");
        monto = teclado.nextDouble();

        if (monto >= 100) {
            descuento = monto * 0.1;
            total = monto - descuento;
        } else {
            total = monto;
        }

        System.out.println("El monto a pagar es: $" + total);

        teclado.close();
    }
}
