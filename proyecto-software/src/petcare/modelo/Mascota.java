package petcare.modelo;

import java.io.Serializable;
import petcare.util.Json;

/** Mascota registrada por un dueño. */
public class Mascota implements Serializable {
    private final String id;
    private final String duenoId;
    private String nombre;
    private String especie;
    private String raza;

    public Mascota(String id, String duenoId, String nombre, String especie, String raza) {
        this.id = id;
        this.duenoId = duenoId;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
    }

    public String toJson() {
        return Json.obj().put("id", id).put("duenoId", duenoId).put("nombre", nombre)
                .put("especie", especie).put("raza", raza).build();
    }

    public String getId() { return id; }
    public String getDuenoId() { return duenoId; }
    public String getNombre() { return nombre; }
}
