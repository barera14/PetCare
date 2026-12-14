package petcare.servicios;

import java.util.Arrays;
import java.util.List;
import petcare.datos.BaseDatos;
import petcare.datos.Persistencia;
import petcare.modelo.*;
import petcare.util.Seguridad;
import petcare.util.ValidacionException;

/** HU03 Publicar servicio, HU04 Buscar y pausar o reactivar servicios. */
public class CatalogoServicio extends ServicioBase {

    public CatalogoServicio(BaseDatos db, Persistencia persistencia) {
        super(db, persistencia);
    }

    public Servicio publicar(String proveedorId, String nombre, String tipo, String precioTexto,
                             String duracion, String zona, String incluye, boolean forzar) {
        Usuario u = usuarioExistente(proveedorId);
        if (u.getRol() != Rol.PROVEEDOR) throw new ValidacionException("rol", "Solo los proveedores publican servicios.");

        long precio = precioTexto == null ? 0 : parsePrecio(precioTexto);
        new ValidacionException.Acumulador()
                .si(vacio(nombre), "pNom", "Escribe el nombre del servicio.")
                .si(precio <= 0, "pPre", "Escribe el precio.")
                .si(vacio(zona) || !Arrays.asList(Servicio.ZONAS).contains(zona), "pZona", "Escoge la zona.")
                .si(vacio(incluye), "pInc", "Describe qué incluye.")
                .si(!Arrays.asList(Servicio.TIPOS).contains(tipo), "pTipo", "Escoge el tipo de servicio.")
                .lanzarSiHay();

        // Mejora de la prueba de usabilidad: si ya existe pausado, se sugiere reactivarlo.
        if (!forzar) db.getServicios().stream()
                .filter(s -> s.getProveedorId().equals(proveedorId) && !s.isActivo()
                        && s.getNombre().equalsIgnoreCase(nombre.trim()))
                .findFirst()
                .ifPresent(s -> { throw new ValidacionException("duplicado", s.getId()); });

        Servicio s = new Servicio(Seguridad.nuevoId(), proveedorId, nombre.trim(), tipo, precio, duracion, zona, incluye.trim());
        db.getServicios().add(s);
        guardar();
        return s;
    }

    public Servicio alternarEstado(String servicioId, String proveedorId) {
        Servicio s = db.servicio(servicioId).orElseThrow(() -> new ValidacionException("servicio", "El servicio no existe."));
        if (!s.getProveedorId().equals(proveedorId)) throw new ValidacionException("rol", "Este servicio no es tuyo.");
        s.alternarEstado();
        guardar();
        return s;
    }

    public List<Servicio> buscar(String tipo, String zona) {
        return db.getServicios().stream().filter(s -> s.coincide(tipo, zona)).toList();
    }

    private static long parsePrecio(String texto) {
        String digitos = texto.replaceAll("\\D", "");
        return digitos.isEmpty() ? 0 : Long.parseLong(digitos);
    }
}
