package petcare.servicios;

import petcare.datos.BaseDatos;
import petcare.datos.Persistencia;
import petcare.modelo.Usuario;
import petcare.util.ValidacionException;

/** Superclase de los servicios de negocio: comparte la base de datos y la persistencia. */
public abstract class ServicioBase {
    protected final BaseDatos db;
    private final Persistencia persistencia;

    protected ServicioBase(BaseDatos db, Persistencia persistencia) {
        this.db = db;
        this.persistencia = persistencia;
    }

    protected void guardar() {
        persistencia.guardar(db);
    }

    protected Usuario usuarioExistente(String id) {
        return db.usuario(id).orElseThrow(() -> new ValidacionException("sesion", "Inicia sesión de nuevo."));
    }

    protected static boolean vacio(String s) {
        return s == null || s.isBlank();
    }
}
