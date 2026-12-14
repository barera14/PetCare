package petcare.modelo;

/** Estados por los que pasa una reserva. */
public enum EstadoReserva {
    PENDIENTE, ACEPTADA, RECHAZADA, COMPLETADA;

    public String codigo() { return name().toLowerCase(); }
}
