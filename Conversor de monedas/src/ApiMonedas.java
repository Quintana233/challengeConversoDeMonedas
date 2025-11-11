import com.google.gson.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiMonedas {
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/39095f417324fdcc67b0ce07/latest/";

    public double obtenerTasaCambio(String base, String destino) {
        try {
            HttpClient cliente = HttpClient.newHttpClient();
            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + base))
                    .GET()
                    .build();

            HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                JsonObject json = JsonParser.parseString(respuesta.body()).getAsJsonObject();
                JsonObject conversionRates = json.getAsJsonObject("conversion_rates");
                if (conversionRates.has(destino)) {
                    return conversionRates.get(destino).getAsDouble();
                } else {
                    System.out.println("⚠️ Moneda destino no encontrada en la API.");
                }
            } else {
                System.out.println("❌ Error en la conexión: " + respuesta.statusCode());
            }

        } catch (Exception e) {
            System.out.println("⚠️ Error al consultar la API: " + e.getMessage());
        }
        return -1;
    }
}
