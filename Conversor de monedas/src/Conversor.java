import java.util.Scanner;

public class Conversor {
    private final ApiMonedas api = new ApiMonedas();
    private final Scanner entrada = new Scanner(System.in);

    public void convertir(String base, String destino) {
        double monto = solicitarMonto();
        if (monto <= 0) {
            System.out.println("❌ El monto debe ser mayor que 0.");
            return;
        }

        double tasa = api.obtenerTasaCambio(base, destino);
        if (tasa != -1) {
            double resultado = monto * tasa;
            System.out.printf("💱 %.2f %s = %.2f %s%n", monto, base, resultado, destino);
        } else {
            System.out.println("❌ No se pudo obtener la tasa de cambio.");
        }
    }

    public void conversionManual() {
        System.out.print("Moneda base (ejemplo: USD): ");
        String base = entrada.next().toUpperCase();
        System.out.print("Moneda destino (ejemplo: ARS): ");
        String destino = entrada.next().toUpperCase();
        convertir(base, destino);
    }

    private double solicitarMonto() {
        System.out.print("Ingrese el monto a convertir: ");
        while (!entrada.hasNextDouble()) {
            System.out.println("❌ Valor no válido. Introduce un número.");
            entrada.next();
        }
        return entrada.nextDouble();
    }
}
