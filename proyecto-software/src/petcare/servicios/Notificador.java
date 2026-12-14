package petcare.servicios;

/**
 * Contrato para avisar a los usuarios. En el MVP se implementa en consola;
 * en la siguiente versión se reemplaza por una implementación que envía correos.
 */
public interface Notificador {
    void notificar(String usuarioId, String mensaje);
}
