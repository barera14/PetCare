package petcare.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import petcare.datos.BaseDatos;
import petcare.modelo.Rol;
import petcare.servicios.CatalogoServicio;
import petcare.servicios.ReservaServicio;
import petcare.servicios.UsuarioServicio;
import petcare.util.Json;
import petcare.util.ValidacionException;

/**
 * Servidor HTTP: entrega la interfaz web (carpeta web/) y expone la API REST
 * que usa el frontend. Cada ruta delega en un servicio de negocio.
 */
public class ServidorWeb {

    /** Cada endpoint recibe la petición y devuelve el id del objeto creado o modificado. */
    @FunctionalInterface
    interface Accion {
        String ejecutar(Peticion p);
    }

    private final BaseDatos db;
    private final Path carpetaWeb;
    private final Map<String, Accion> rutas = new LinkedHashMap<>();

    public ServidorWeb(BaseDatos db, Path carpetaWeb, UsuarioServicio usuarios,
                       CatalogoServicio catalogo, ReservaServicio reservas) {
        this.db = db;
        this.carpetaWeb = carpetaWeb;

        rutas.put("/api/estado", p -> "");
        rutas.put("/api/registro", p -> usuarios.registrar(Rol.desdeCodigo(p.get("rol")), p.get("nombre"), p.get("negocio"),
                p.get("email"), p.get("tel"), p.get("password"), p.getBool("autoriza")).getId());
        rutas.put("/api/login", p -> usuarios.iniciarSesion(p.get("email"), p.get("password")).getId());
        rutas.put("/api/mascotas", p -> usuarios.agregarMascota(p.get("duenoId"), p.get("nombre"), p.get("especie"), p.get("raza")).getId());
        rutas.put("/api/servicios", p -> catalogo.publicar(p.get("provId"), p.get("nombre"), p.get("tipo"), p.get("precio"),
                p.get("duracion"), p.get("zona"), p.get("incluye"), p.getBool("forzar")).getId());
        rutas.put("/api/servicios/estado", p -> catalogo.alternarEstado(p.get("id"), p.get("provId")).getId());
        rutas.put("/api/reservas", p -> reservas.solicitar(p.get("duenoId"), p.get("servicioId"), p.get("mascotaId"),
                p.get("fecha"), p.get("hora")).getId());
        rutas.put("/api/reservas/responder", p -> reservas.responder(p.get("id"), p.get("provId"), p.get("accion")).getId());
        rutas.put("/api/calificaciones", p -> {
            reservas.calificar(p.get("reservaId"), p.get("duenoId"), p.getInt("estrellas"), p.get("comentario"));
            return p.get("reservaId");
        });
    }

    public void iniciar(int puerto) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(puerto), 0);
        server.createContext("/", this::atender);
        server.start();
        System.out.println("PetCare corriendo en http://localhost:" + puerto);
    }

    private void atender(HttpExchange ex) throws IOException {
        String ruta = ex.getRequestURI().getPath();
        try {
            if (ruta.startsWith("/api/")) {
                atenderApi(ex, ruta);
            } else {
                Path archivo = carpetaWeb.resolve("index.html");
                responder(ex, 200, "text/html; charset=utf-8", Files.readAllBytes(archivo));
            }
        } catch (Exception e) {
            e.printStackTrace();
            responder(ex, 500, "application/json", "{\"ok\":false,\"errores\":{\"general\":\"Error del servidor\"}}".getBytes(StandardCharsets.UTF_8));
        }
    }

    private void atenderApi(HttpExchange ex, String ruta) throws IOException {
        Accion accion = rutas.get(ruta);
        if (accion == null) {
            responder(ex, 404, "application/json", "{\"ok\":false}".getBytes(StandardCharsets.UTF_8));
            return;
        }
        String json;
        int codigo;
        synchronized (db) { // una petición a la vez para no corromper los datos
            try {
                String id = accion.ejecutar(new Peticion(ex));
                json = Json.obj().put("ok", true).put("id", id).raw("estado", estadoJson()).build();
                codigo = 200;
            } catch (ValidacionException e) {
                Json errores = Json.obj();
                e.getErrores().forEach(errores::put);
                json = Json.obj().put("ok", false).raw("errores", errores.build()).build();
                codigo = 400;
            }
        }
        responder(ex, codigo, "application/json; charset=utf-8", json.getBytes(StandardCharsets.UTF_8));
    }

    /** Todo lo que el frontend necesita para dibujar las pantallas (sin contraseñas). */
    private String estadoJson() {
        return Json.obj()
                .raw("users", Json.lista(db.getUsuarios(), u -> u.toJson()))
                .raw("mascotas", Json.lista(db.getMascotas(), m -> m.toJson()))
                .raw("servicios", Json.lista(db.getServicios(), s -> s.toJson()))
                .raw("reservas", Json.lista(db.getReservas(), r -> r.toJson()))
                .raw("calificaciones", Json.lista(db.getCalificaciones(), c -> c.toJson()))
                .build();
    }

    private static void responder(HttpExchange ex, int codigo, String tipo, byte[] cuerpo) throws IOException {
        ex.getResponseHeaders().set("Content-Type", tipo);
        ex.sendResponseHeaders(codigo, cuerpo.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(cuerpo);
        }
    }
}
