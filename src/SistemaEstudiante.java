import java.util.Scanner;

public class SistemaEstudiante {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Crear objeto estudiante
        Estudiante est = new Estudiante();

        // Pedir datos
        System.out.print("Ingrese el nombre del estudiante: ");
        est.nombre = teclado.nextLine();

        System.out.print("Ingrese el curso: ");
        est.curso = teclado.nextLine();

        System.out.print("Ingrese nota 1: ");
        est.nota1 = teclado.nextDouble();

        System.out.print("Ingrese nota 2: ");
        est.nota2 = teclado.nextDouble();

        System.out.print("Ingrese nota 3: ");
        est.nota3 = teclado.nextDouble();

        // Calcular promedio
        double promedio = est.calcularPromedio();

        // Mostrar resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Nombre: " + est.nombre);
        System.out.println("Curso: " + est.curso);
        System.out.println("Promedio: " + promedio);
        System.out.println("Estado: " + est.estado());

        teclado.close();
    }
}
