// Aprobado o reprobado
// Un estudiante aprueba si su nota es mayor o igual a 60.
// El programa debe mostrar si el estudiante aprueba o reprueba según su calificación.

import java.util.Scanner;

public class AprovadoReprovado {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double nota;
        String mensaje;

        System.out.print("Ingrese la nota: ");
        nota = teclado.nextDouble();

        if (nota >= 60) {
            mensaje = "El estudiante aprueba";
        } else {
            mensaje = "El estudiante reproba";
        }

        System.out.println(mensaje);

        teclado.close();
    }
}
