package ejercicios;

import java.util.Scanner;

public class VerificarEdadVotar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = input.nextInt();

        if (edad >= 18) {
            System.out.println("✅ Eres elegible para votar.");
        } else {
            System.out.println("❌ No puedes votar, debes tener al menos 18 años.");
        }
    }
}
