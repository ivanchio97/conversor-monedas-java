import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Conversor {

    private static final String API_KEY = "";

    public static double convertir(double cantidad, String base, String destino) {

        try {
            String url = "https://v6.exchangerate-api.com/v6/"
                    + API_KEY + "/latest/" + base;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            String json = response.body();

            // Buscar la tasa manualmente en el JSON
            String clave = "\"" + destino + "\":";
            int index = json.indexOf(clave);

            if (index == -1) {
                System.out.println("Moneda no encontrada");
                return 0;
            }

            int inicio = index + clave.length();
            int fin = json.indexOf(",", inicio);

            if (fin == -1) {
                fin = json.indexOf("}", inicio);
            }

            double tasa = Double.parseDouble(json.substring(inicio, fin));
            System.out.println("La cantidad es: " + cantidad * tasa + destino );
            return cantidad * tasa;

        } catch (Exception e) {
            System.out.println("Error en la conversión");
            return 0;
        }
    }
}
