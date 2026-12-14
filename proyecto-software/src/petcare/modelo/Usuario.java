package petcare.modelo;

import java.io.Serializable;
import petcare.util.Json;

/**
 * Clase abstracta base para los dos tipos de usuario de PetCare.
 * Aplica encapsulamiento (atributos privados) y es la superclase de Dueno y Proveedor.
 */
public abstract class Usuario implements Serializable {
    private final String id;
    private String nombre;
    private String email;
    private String telefono;
    private String passwordHash; // nunca se guarda la contraseña en texto plano

    protected Usuario(String id, String nombre, String email, String telefono, String passwordHash) {
        this.id = id;
        this.nombre = nombre;
        this.email = email.toLowerCase().trim();
        this.telefono = telefono;
        this.passwordHash = passwordHash;
    }

    /** Polimorfismo: cada subclase dice cuál es su rol. */
    public abstract Rol getRol();

    public boolean validarPassword(String hash) {
        return passwordHash.equals(hash);
    }

    /** Representación JSON que se envía al navegador (sin la contraseña). */
    public String toJson() {
        return Json.obj()
                .put("id", id).put("rol", getRol().codigo()).put("nombre", nombre)
                .put("email", email).put("tel", telefono)
                .put("negocio", this instanceof Proveedor p ? p.getNegocio() : "")
                .build();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
}
