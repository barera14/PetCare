package petcare.modelo;

import java.io.Serializable;
import java.time.LocalDate;
import petcare.util.Json;
import petcare.util.ValidacionException;

/**
 * Reserva de un servicio. La propia clase controla las transiciones de estado,
 * así no se puede, por ejemplo, completar una reserva que nunca fue aceptada.
 */
public class Reserva implements Serializable {
    private final String id;
    private final String servicioId;
    private final String duenoId;
    private final String proveedorId;
    private final String mascotaId;
    private final LocalDate fecha;
    private final String hora;
    private EstadoReserva estado = EstadoReserva.PENDIENTE;

    public Reserva(String id, String servicioId, String duenoId, String proveedorId,
                   String mascotaId, LocalDate fecha, String hora) {
        this.id = id;
        this.servicioId = servicioId;
        this.duenoId = duenoId;
        this.proveedorId = proveedorId;
        this.mascotaId = mascotaId;
        this.fecha = fecha;
        this.hora = hora;
    }

    public void aceptar() { cambiar(EstadoReserva.PENDIENTE, EstadoReserva.ACEPTADA); }
    public void rechazar() { cambiar(EstadoReserva.PENDIENTE, EstadoReserva.RECHAZADA); }
    public void completar() { cambiar(EstadoReserva.ACEPTADA, EstadoReserva.COMPLETADA); }

    private void cambiar(EstadoReserva desde, EstadoReserva hacia) {
        if (estado != desde) {
            throw new ValidacionException("estado", "La reserva está " + estado.codigo() + " y no se puede pasar a " + hacia.codigo() + ".");
        }
        estado = hacia;
    }

    public String toJson() {
        return Json.obj().put("id", id).put("servicioId", servicioId).put("duenoId", duenoId)
                .put("provId", proveedorId).put("mascotaId", mascotaId)
                .put("fecha", fecha.toString()).put("hora", hora).put("estado", estado.codigo()).build();
    }

    public String getId() { return id; }
    public String getServicioId() { return servicioId; }
    public String getDuenoId() { return duenoId; }
    public String getProveedorId() { return proveedorId; }
    public EstadoReserva getEstado() { return estado; }
    public LocalDate getFecha() { return fecha; }
}
