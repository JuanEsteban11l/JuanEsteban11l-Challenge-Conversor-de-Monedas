import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class Api {
    static final String VARIABLE_CLAVE = "EXCHANGE_RATE_API_KEY";

    public static double obtenerTasaConversion(String monedaOrigen, String monedaDestino) throws IOException {
        // La clave se lee del sistema para que nunca quede escrita en el código.
        String apiKey = System.getenv(VARIABLE_CLAVE);
        if (apiKey == null || apiKey.isBlank()) {
            throw new IOException("falta la variable de entorno " + VARIABLE_CLAVE + " (mira el README)");
        }

        String url = "https://v6.exchangerate-api.com/v6/" + apiKey.trim() + "/latest/" + monedaOrigen;
        HttpURLConnection conexion = (HttpURLConnection) URI.create(url).toURL().openConnection();
        conexion.setRequestMethod("GET");
        conexion.setConnectTimeout(10_000);
        conexion.setReadTimeout(10_000);

        // Sin esta comprobación, el mensaje de error de Java mostraría la URL completa, con la clave incluida.
        int codigo = conexion.getResponseCode();
        if (codigo != HttpURLConnection.HTTP_OK) {
            throw new IOException("el servicio respondió con el código " + codigo + "; revisa que tu clave sea válida");
        }

        StringBuilder respuesta = new StringBuilder();
        try (BufferedReader lector = new BufferedReader(
                new InputStreamReader(conexion.getInputStream(), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                respuesta.append(linea);
            }
        }

        return leerTasa(respuesta.toString(), monedaDestino);
    }

    // Separado de la conexión para poder probarlo sin internet.
    static double leerTasa(String json, String monedaDestino) {
        return new JSONObject(json).getJSONObject("conversion_rates").getDouble(monedaDestino);
    }
}
