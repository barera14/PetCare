package petcare.datos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import petcare.modelo.*;

/** Contenedor de todas las colecciones de la aplicación, con consultas básicas. */
public class BaseDatos implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Mascota> mascotas = new ArrayList<>();
    private final List<Servicio> servicios = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Calificacion> calificaciones = new ArrayList<>();

    public List<Usuario> getUsuarios() { return usuarios; }
    public List<Mascota> getMascotas() { return mascotas; }
    public List<Servicio> getServicios() { return servicios; }
    public List<Reserva> getReservas() { return reservas; }
    public List<Calificacion> getCalificaciones() { return calificaciones; }

    public Optional<Usuario> usuarioPorEmail(String email) {
        return usuarios.stream().filter(u -> u.getEmail().equalsIgnoreCase(email.trim())).findFirst();
    }

    public Optional<Usuario> usuario(String id) {
        return usuarios.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    public Optional<Servicio> servicio(String id) {
        return servicios.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    public Optional<Reserva> reserva(String id) {
        return reservas.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public Optional<Mascota> mascota(String id) {
        return mascotas.stream().filter(m -> m.getId().equals(id)).findFirst();
    }
}
