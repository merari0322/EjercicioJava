// Conversión de monedas
// Crear un algoritmo que reciba una cantidad de dinero en dólares y la convierta a euros, sabiendo que 1 dólar equivale a 0.92 euros.

import java.util.Scanner;   

public class ConversionMonedas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double dinero;
        double euros;

        System.out.print("Ingrese la cantidad de dinero en dólares: ");
        dinero = teclado.nextDouble();

        euros = dinero * 0.92;

        System.out.println("El dinero en euros es: $" + euros);

        teclado.close();
    }
    
}
