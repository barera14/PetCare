package petcare.servicios;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import petcare.datos.BaseDatos;

/** Implementación del Notificador que simula el correo escribiéndolo en la consola. */
public class NotificadorConsola implements Notificador {
    private final BaseDatos db;

    public NotificadorConsola(BaseDatos db) {
        this.db = db;
    }

    @Override
    public void notificar(String usuarioId, String mensaje) {
        String correo = db.usuario(usuarioId).map(u -> u.getEmail()).orElse("desconocido");
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("[" + hora + "] Correo para " + correo + ": " + mensaje);
    }
}
