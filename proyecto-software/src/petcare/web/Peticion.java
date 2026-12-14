package petcare.web;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/** Lee los parámetros que envía el navegador (formulario URL-encoded). */
public class Peticion {
    private final Map<String, String> params = new HashMap<>();

    public Peticion(HttpExchange ex) throws IOException {
        String cuerpo = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String query = ex.getRequestURI().getRawQuery();
        leer(query);
        leer(cuerpo);
    }

    private void leer(String texto) {
        if (texto == null || texto.isBlank()) return;
        for (String par : texto.split("&")) {
            String[] kv = par.split("=", 2);
            String k = URLDecoder.decode(kv[0], StandardCharsets.UTF_8);
            String v = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";
            params.put(k, v);
        }
    }

    public String get(String clave) { return params.getOrDefault(clave, ""); }

    public int getInt(String clave) {
        try { return Integer.parseInt(get(clave)); } catch (NumberFormatException e) { return 0; }
    }

    public boolean getBool(String clave) { return "true".equals(get(clave)); }
}
