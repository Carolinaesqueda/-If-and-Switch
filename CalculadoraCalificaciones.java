package ejercicios;

import java.util.Scanner;

public class CalculadoraCalificaciones {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Calculadora de Calificaciones Finales ===");
        System.out.print("Ingrese la calificación de los Parciales (0-100): ");
        double parciales = input.nextDouble();

        System.out.print("Ingrese la calificación del Proyecto (0-100): ");
        double proyecto = input.nextDouble();

        System.out.print("Ingrese la calificación del Examen Final (0-100): ");
        double examen = input.nextDouble();

        if (parciales < 0 || parciales > 100 || proyecto < 0 || proyecto > 100 || examen < 0 || examen > 100) {
            System.out.println("⚠️ Error: Las calificaciones deben estar entre 0 y 100.");
        } else {
            double notaFinal = (parciales * 0.4) + (proyecto * 0.3) + (examen * 0.3);
            System.out.println("La calificación final es: " + notaFinal);
        }
    }
}
