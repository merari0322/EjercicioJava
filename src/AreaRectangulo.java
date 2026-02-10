// Área de un rectángulo
// Diseñar un algoritmo que reciba la base y la altura de un rectángulo y muestre su área y su perímetro.

import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args ){

        Scanner teclado = new Scanner(System.in);

        double base;
        double altura;
        double area;
        double perimetro;   

        System.out.print("Ingrese la base del rectangulo: ");
        base = teclado.nextDouble();

        System.out.print("Ingrese la altura del rectangulo: ");
        altura = teclado.nextDouble();

        area = base * altura;
        perimetro = 2 * (base + altura);

        System.out.println("La area del rectangulo es: " + area);
        System.out.println("El perimetro del rectangulo es: " + perimetro);

        teclado.close();

    }
}
