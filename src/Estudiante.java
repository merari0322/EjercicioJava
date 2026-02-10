public class Estudiante {

    // Atributos
    String nombre;
    String curso;
    double nota1;
    double nota2;
    double nota3;

    // Método para calcular promedio
    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    // Método para saber si aprueba o reprueba
    public String estado() {
        double promedio = calcularPromedio();
        if (promedio >= 3.0) {
            return "Aprueba";
        } else {
            return "Reprueba";
        }
    }
}
