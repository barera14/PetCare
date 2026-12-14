package petcare.util;

import java.util.Collection;
import java.util.function.Function;

/** Constructor sencillo de JSON para no depender de librerías externas. */
public final class Json {
    private final StringBuilder sb = new StringBuilder("{");
    private boolean primero = true;

    private Json() {}

    public static Json obj() { return new Json(); }

    private Json clave(String k) {
        if (!primero) sb.append(',');
        primero = false;
        sb.append('"').append(k).append("\":");
        return this;
    }

    public Json put(String k, String v) { clave(k).sb.append(texto(v)); return this; }
    public Json put(String k, long v) { clave(k).sb.append(v); return this; }
    public Json put(String k, boolean v) { clave(k).sb.append(v); return this; }
    public Json raw(String k, String json) { clave(k).sb.append(json); return this; }

    public String build() { return sb.append('}').toString(); }

    public static <T> String lista(Collection<T> items, Function<T, String> aJson) {
        StringBuilder s = new StringBuilder("[");
        for (T it : items) {
            if (s.length() > 1) s.append(',');
            s.append(aJson.apply(it));
        }
        return s.append(']').toString();
    }

    public static String texto(String v) {
        if (v == null) return "null";
        StringBuilder s = new StringBuilder("\"");
        for (char c : v.toCharArray()) {
            switch (c) {
                case '"' -> s.append("\\\"");
                case '\\' -> s.append("\\\\");
                case '\n' -> s.append("\\n");
                case '\r' -> s.append("\\r");
                case '\t' -> s.append("\\t");
                default -> {
                    if (c < 0x20) s.append(String.format("\\u%04x", (int) c));
                    else s.append(c);
                }
            }
        }
        return s.append('"').toString();
    }
}
