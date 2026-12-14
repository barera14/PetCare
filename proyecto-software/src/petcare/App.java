package petcare;

import java.nio.file.Path;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import petcare.datos.BaseDatos;
import petcare.datos.Persistencia;
import petcare.datos.PersistenciaArchivo;
import petcare.servicios.*;
import petcare.web.ServidorWeb;

/** Punto de entrada: arma las piezas (inyección de dependencias manual) y arranca el servidor. */
public class App {
    public static void main(String[] args) throws Exception {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        int puerto = args.length > 0 ? Integer.parseInt(args[0]) : 8080;

        Persistencia persistencia = new PersistenciaArchivo(Path.of("petcare.dat"));
        BaseDatos db = persistencia.cargar();
        Notificador notificador = new NotificadorConsola(db);

        UsuarioServicio usuarios = new UsuarioServicio(db, persistencia);
        CatalogoServicio catalogo = new CatalogoServicio(db, persistencia);
        ReservaServicio reservas = new ReservaServicio(db, persistencia, notificador);

        new ServidorWeb(db, Path.of("web"), usuarios, catalogo, reservas).iniciar(puerto);

        // HU08: revisa una vez al día las citas de mañana y envía el recordatorio.
        Executors.newSingleThreadScheduledExecutor().scheduleAtFixedRate(() -> {
            synchronized (db) { reservas.enviarRecordatorios(); }
        }, 0, 24, TimeUnit.HOURS);
    }
}
