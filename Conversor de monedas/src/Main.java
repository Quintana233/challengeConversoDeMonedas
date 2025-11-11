import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Conversor conversor = new Conversor();
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("\n===== CONVERSOR DE MONEDAS =====");
            System.out.println("1. USD → ARS (Peso Argentino)");
            System.out.println("2. USD → BOB (Boliviano)");
            System.out.println("3. USD → BRL (Real Brasileño)");
            System.out.println("4. USD → CLP (Peso Chileno)");
            System.out.println("5. USD → COP (Peso Colombiano)");
            System.out.println("6. Conversión manual");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> conversor.convertir("USD", "ARS");
                case 2 -> conversor.convertir("USD", "BOB");
                case 3 -> conversor.convertir("USD", "BRL");
                case 4 -> conversor.convertir("USD", "CLP");
                case 5 -> conversor.convertir("USD", "COP");
                case 6 -> conversor.conversionManual();
                case 7 -> System.out.println("👋 Programa finalizado. ¡Gracias por usar el conversor!");
                default -> System.out.println("⚠️ Opción no válida, intenta de nuevo.");
            }
        }
        entrada.close();
    }
}
