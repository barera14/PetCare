package petcare.modelo;

/** Roles posibles dentro de la aplicación. */
public enum Rol {
    DUENO("dueno"), PROVEEDOR("proveedor");

    private final String codigo;
    Rol(String codigo) { this.codigo = codigo; }
    public String codigo() { return codigo; }

    public static Rol desdeCodigo(String c) {
        return "proveedor".equals(c) ? PROVEEDOR : DUENO;
    }
}
