package petcare.modelo;

import java.io.Serializable;
import petcare.util.Json;

/** Servicio publicado por un proveedor. */
public class Servicio implements Serializable {
    public static final String[] TIPOS = {"Veterinaria", "Baño y peluquería", "Paseo", "Guardería"};
    public static final String[] ZONAS = {"Chapinero", "Suba", "Usaquén", "Kennedy"};

    private final String id;
    private final String proveedorId;
    private String nombre;
    private String tipo;
    private long precio;
    private String duracion;
    private String zona;
    private String incluye;
    private boolean activo = true;

    public Servicio(String id, String proveedorId, String nombre, String tipo, long precio,
                    String duracion, String zona, String incluye) {
        this.id = id;
        this.proveedorId = proveedorId;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.duracion = duracion;
        this.zona = zona;
        this.incluye = incluye;
    }

    /** Pausa el servicio si está activo, o lo reactiva si está pausado. */
    public void alternarEstado() { activo = !activo; }

    public boolean coincide(String tipoBuscado, String zonaBuscada) {
        return activo
                && (tipoBuscado == null || tipoBuscado.isBlank() || tipo.equals(tipoBuscado))
                && (zonaBuscada == null || zonaBuscada.isBlank() || zona.equals(zonaBuscada));
    }

    public String toJson() {
        return Json.obj().put("id", id).put("provId", proveedorId).put("nombre", nombre)
                .put("tipo", tipo).put("precio", precio).put("duracion", duracion)
                .put("zona", zona).put("incluye", incluye).put("activo", activo).build();
    }

    public String getId() { return id; }
    public String getProveedorId() { return proveedorId; }
    public String getNombre() { return nombre; }
    public boolean isActivo() { return activo; }
}
