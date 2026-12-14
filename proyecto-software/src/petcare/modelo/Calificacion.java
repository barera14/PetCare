package petcare.modelo;

import java.io.Serializable;
import petcare.util.Json;
import petcare.util.ValidacionException;

/** Calificación de 1 a 5 estrellas que deja un dueño después de un servicio. */
public class Calificacion implements Serializable {
    private final String id;
    private final String reservaId;
    private final String servicioId;
    private final String duenoId;
    private final int estrellas;
    private final String comentario;

    public Calificacion(String id, String reservaId, String servicioId, String duenoId, int estrellas, String comentario) {
        if (estrellas < 1 || estrellas > 5) {
            throw new ValidacionException("estrellas", "La calificación debe estar entre 1 y 5 estrellas.");
        }
        this.id = id;
        this.reservaId = reservaId;
        this.servicioId = servicioId;
        this.duenoId = duenoId;
        this.estrellas = estrellas;
        this.comentario = comentario;
    }

    public String toJson() {
        return Json.obj().put("id", id).put("reservaId", reservaId).put("servicioId", servicioId)
                .put("duenoId", duenoId).put("estrellas", estrellas).put("comentario", comentario).build();
    }

    public String getReservaId() { return reservaId; }
    public String getServicioId() { return servicioId; }
    public int getEstrellas() { return estrellas; }
}
