package ejercicios;

import java.util.Scanner;

public class Informacion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Información Rápida ===");
        System.out.println("Elige una opción:");
        System.out.println("1. Artista");
        System.out.println("2. Película");
        System.out.println("3. Serie");
        System.out.println("4. Canción");
        System.out.println("5. Videojuego");

        int opcion = input.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Artista: The Weeknd - Cantante canadiense famoso por 'Blinding Lights'.");
                break;
            case 2:
                System.out.println("Película: Inception - Dirigida por Christopher Nolan, trata sobre sueños lúcidos.");
                break;
            case 3:
                System.out.println("Serie: Stranger Things - Serie de ciencia ficción ambientada en los 80s.");
                break;
            case 4:
                System.out.println("Canción: Bohemian Rhapsody - Clásico de Queen lanzado en 1975.");
                break;
            case 5:
                System.out.println("Videojuego: The Legend of Zelda - Aventura de acción de Nintendo.");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
}
