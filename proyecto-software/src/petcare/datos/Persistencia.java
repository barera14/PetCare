package petcare.datos;

/**
 * Contrato de persistencia. Gracias a esta interfaz, la aplicación puede pasar
 * de guardar en archivo a una base de datos (SQL Server, PostgreSQL) sin cambiar
 * el resto del código.
 */
public interface Persistencia {
    BaseDatos cargar();
    void guardar(BaseDatos db);
}
