package ejercicios;

import java.util.Scanner;

public class EvaluacionLetras {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese su calificación numérica (0-100): ");
        int nota = input.nextInt();

        char letra;

        if (nota >= 90 && nota <= 100) letra = 'A';
        else if (nota >= 80) letra = 'B';
        else if (nota >= 70) letra = 'C';
        else if (nota >= 60) letra = 'D';
        else letra = 'F';

        System.out.println("Su calificación con letra es: " + letra);
    }
}
