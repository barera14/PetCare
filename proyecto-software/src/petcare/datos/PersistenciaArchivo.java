package petcare.datos;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

/** Guarda la base de datos serializada en un archivo (petcare.dat). */
public class PersistenciaArchivo implements Persistencia {
    private final Path archivo;

    public PersistenciaArchivo(Path archivo) {
        this.archivo = archivo;
    }

    @Override
    public BaseDatos cargar() {
        if (!Files.exists(archivo)) {
            BaseDatos db = DatosIniciales.crear();
            guardar(db);
            return db;
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(archivo))) {
            return (BaseDatos) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("No se pudo leer " + archivo, e);
        }
    }

    @Override
    public synchronized void guardar(BaseDatos db) {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(archivo))) {
            out.writeObject(db);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar " + archivo, e);
        }
    }
}
