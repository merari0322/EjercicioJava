// Cálculo de salario semanal
// Un trabajador recibe un pago fijo por hora.
// El programa debe solicitar la cantidad de horas trabajadas en la semana y el pago por hora, y calcular el salario semanal total.

import java.util.Scanner;

public class SalarioSemanal {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);

        double horasTrabajadas;
        double pagoPorHora;
        double salarioSemanal;

        System.out.print("Ingrese las horas trabajadas en la semana: ");
        horasTrabajadas = teclado.nextDouble();

        System.out.print("Ingrese el pago por hora: ");
        pagoPorHora = teclado.nextDouble();

        salarioSemanal = horasTrabajadas * pagoPorHora;

        System.out.println("El salario semanal es: $" + salarioSemanal);

        teclado.close();
    }
}
