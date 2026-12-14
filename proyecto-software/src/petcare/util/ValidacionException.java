package petcare.util;

import java.util.LinkedHashMap;
import java.util.Map;

/** Error de negocio con los campos que fallaron, para mostrarlos bajo cada campo en pantalla. */
public class ValidacionException extends RuntimeException {
    private final Map<String, String> errores;

    public ValidacionException(String campo, String mensaje) {
        this(Map.of(campo, mensaje));
    }

    public ValidacionException(Map<String, String> errores) {
        super(String.join(" ", errores.values()));
        this.errores = new LinkedHashMap<>(errores);
    }

    public Map<String, String> getErrores() { return errores; }

    /** Ayuda para acumular varios errores antes de lanzar la excepción. */
    public static class Acumulador {
        private final Map<String, String> errores = new LinkedHashMap<>();

        public Acumulador si(boolean condicion, String campo, String mensaje) {
            if (condicion && !errores.containsKey(campo)) errores.put(campo, mensaje);
            return this;
        }

        public void lanzarSiHay() {
            if (!errores.isEmpty()) throw new ValidacionException(errores);
        }
    }
}
