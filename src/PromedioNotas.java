
// Promedio de notas
// Un estudiante tiene tres calificaciones.
// El programa debe calcular y mostrar el promedio final.

import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {        

        Scanner teclado = new Scanner(System.in);

        double nota1;
        double nota2;
        double nota3;
        double promedio;

        System.out.print("Ingrese la primera nota: ");
        nota1 = teclado.nextDouble();

        System.out.print("Ingrese la segunda nota: ");
        nota2 = teclado.nextDouble();

        System.out.print("Ingrese la tercera nota: ");
        nota3 = teclado.nextDouble();

        promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("El promedio final es: " + promedio);

        teclado.close();
    }
    
}
