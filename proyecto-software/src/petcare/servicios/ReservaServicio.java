package petcare.servicios;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import petcare.datos.BaseDatos;
import petcare.datos.Persistencia;
import petcare.modelo.*;
import petcare.util.Seguridad;
import petcare.util.ValidacionException;

/** HU06 Reservar, HU07 Aceptar o rechazar, HU08 Recordatorio y HU09 Calificar. */
public class ReservaServicio extends ServicioBase {
    private final Notificador notificador;

    public ReservaServicio(BaseDatos db, Persistencia persistencia, Notificador notificador) {
        super(db, persistencia);
        this.notificador = notificador;
    }

    public Reserva solicitar(String duenoId, String servicioId, String mascotaId, String fechaTexto, String hora) {
        Usuario dueno = usuarioExistente(duenoId);
        Servicio servicio = db.servicio(servicioId)
                .filter(Servicio::isActivo)
                .orElseThrow(() -> new ValidacionException("servicio", "El servicio ya no está disponible."));

        LocalDate fecha = null;
        try { fecha = LocalDate.parse(fechaTexto); } catch (DateTimeParseException | NullPointerException ignored) { }

        boolean mascotaValida = db.mascota(mascotaId).map(m -> m.getDuenoId().equals(duenoId)).orElse(false);
        new ValidacionException.Acumulador()
                .si(dueno.getRol() != Rol.DUENO, "rol", "Solo los dueños pueden reservar.")
                .si(fecha == null, "fecha", "Escoge una fecha.")
                .si(fecha != null && fecha.isBefore(LocalDate.now()), "fecha", "No puedes escoger una fecha pasada.")
                .si(vacio(hora), "hora", "Escoge una hora.")
                .si(!mascotaValida, "masc", "Escoge para cuál de tus mascotas es.")
                .lanzarSiHay();

        Reserva r = new Reserva(Seguridad.nuevoId(), servicioId, duenoId, servicio.getProveedorId(), mascotaId, fecha, hora);
        db.getReservas().add(r);
        guardar();
        notificador.notificar(servicio.getProveedorId(), "Nueva solicitud de reserva para " + servicio.getNombre());
        return r;
    }

    public Reserva responder(String reservaId, String proveedorId, String accion) {
        Reserva r = db.reserva(reservaId).orElseThrow(() -> new ValidacionException("reserva", "La reserva no existe."));
        if (!r.getProveedorId().equals(proveedorId)) throw new ValidacionException("rol", "Esta solicitud no es tuya.");
        switch (accion) {
            case "aceptar" -> {
                r.aceptar();
                notificador.notificar(r.getDuenoId(), "Tu reserva fue aceptada. Te enviaremos un recordatorio un día antes.");
            }
            case "rechazar" -> {
                r.rechazar();
                notificador.notificar(r.getDuenoId(), "Tu reserva fue rechazada. Busca otra opción en PetCare.");
            }
            case "completar" -> r.completar();
            default -> throw new ValidacionException("accion", "Acción no válida.");
        }
        guardar();
        return r;
    }

    public Calificacion calificar(String reservaId, String duenoId, int estrellas, String comentario) {
        Reserva r = db.reserva(reservaId).orElseThrow(() -> new ValidacionException("reserva", "La reserva no existe."));
        new ValidacionException.Acumulador()
                .si(!r.getDuenoId().equals(duenoId), "rol", "Solo el dueño de la reserva puede calificarla.")
                .si(r.getEstado() != EstadoReserva.COMPLETADA, "estado", "Solo puedes calificar después de completado el servicio.")
                .si(db.getCalificaciones().stream().anyMatch(c -> c.getReservaId().equals(reservaId)), "repetida", "Ya calificaste esta reserva.")
                .lanzarSiHay();
        Calificacion c = new Calificacion(Seguridad.nuevoId(), reservaId, r.getServicioId(), duenoId, estrellas,
                comentario == null ? "" : comentario.trim());
        db.getCalificaciones().add(c);
        guardar();
        return c;
    }

    /** HU08: busca las reservas aceptadas de mañana y envía el recordatorio. */
    public int enviarRecordatorios() {
        LocalDate manana = LocalDate.now().plusDays(1);
        int enviados = 0;
        for (Reserva r : db.getReservas()) {
            if (r.getEstado() == EstadoReserva.ACEPTADA && r.getFecha().equals(manana)) {
                notificador.notificar(r.getDuenoId(), "Recordatorio: mañana tienes una cita en PetCare.");
                enviados++;
            }
        }
        return enviados;
    }
}
