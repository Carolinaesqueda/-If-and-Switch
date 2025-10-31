package ejercicios;

import java.util.Scanner;

public class ConversorMonedas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese la cantidad en pesos mexicanos: ");
        double pesos = input.nextDouble();

        System.out.println("Seleccione la moneda a convertir:");
        System.out.println("1. Dólar (USD)");
        System.out.println("2. Euro (EUR)");
        System.out.println("3. Bath (THB)");
        System.out.println("4. Yen (JPY)");
        System.out.println("5. Won (KRW)");
        System.out.println("6. Dólar Australiano (AUD)");
        System.out.println("7. Sol (PEN)");
        System.out.println("8. Dólar Canadiense (CAD)");
        System.out.println("9. Bolívar (VES)");
        System.out.println("10. Peso Argentino (ARS)");

        int opcion = input.nextInt();
        double convertido;

        switch (opcion) {
            case 1 -> convertido = pesos / 18.0; // Aproximado
            case 2 -> convertido = pesos / 19.2;
            case 3 -> convertido = pesos / 0.51;
            case 4 -> convertido = pesos / 0.12;
            case 5 -> convertido = pesos / 0.013;
            case 6 -> convertido = pesos / 12.3;
            case 7 -> convertido = pesos / 5.1;
            case 8 -> convertido = pesos / 13.2;
            case 9 -> convertido = pesos / 0.05;
            case 10 -> convertido = pesos / 0.15;
            default -> {
                System.out.println("Opción no válida");
                return;
            }
        }

        System.out.println("Equivale a: " + convertido + " unidades de la moneda seleccionada.");
    }
}
