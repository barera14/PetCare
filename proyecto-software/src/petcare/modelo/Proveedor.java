package petcare.modelo;

/** Proveedor de servicios (veterinaria, peluquería, paseador, guardería). Hereda de Usuario. */
public class Proveedor extends Usuario {
    private String negocio;

    public Proveedor(String id, String nombre, String email, String telefono, String passwordHash, String negocio) {
        super(id, nombre, email, telefono, passwordHash);
        this.negocio = negocio;
    }

    @Override
    public Rol getRol() { return Rol.PROVEEDOR; }

    public String getNegocio() { return negocio; }
}
