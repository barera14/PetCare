package petcare.modelo;

/** Dueño de mascota: busca servicios, reserva y califica. Hereda de Usuario. */
public class Dueno extends Usuario {
    public Dueno(String id, String nombre, String email, String telefono, String passwordHash) {
        super(id, nombre, email, telefono, passwordHash);
    }

    @Override
    public Rol getRol() { return Rol.DUENO; }
}
