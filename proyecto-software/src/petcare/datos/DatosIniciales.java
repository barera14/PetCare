package petcare.datos;

import java.time.LocalDate;
import petcare.modelo.*;
import petcare.util.Seguridad;

/** Datos de demostración que se cargan la primera vez que se ejecuta la aplicación. */
public final class DatosIniciales {
    private DatosIniciales() {}

    public static BaseDatos crear() {
        BaseDatos db = new BaseDatos();
        String pass = Seguridad.sha256("123456");

        db.getUsuarios().add(new Dueno("u1", "Laura Gómez", "laura@petcare.co", "3001234567", pass));
        db.getUsuarios().add(new Dueno("u2", "Andrés Rojas", "andres@petcare.co", "3001234567", pass));
        db.getUsuarios().add(new Proveedor("p1", "Carolina Díaz", "carolina@petcare.co", "3001234567", pass, "Peluquería Patitas"));
        db.getUsuarios().add(new Proveedor("p2", "Dr. Ramírez", "vet@petcare.co", "3001234567", pass, "Vet Huellitas"));
        db.getUsuarios().add(new Proveedor("p3", "Juan Pérez", "juan@petcare.co", "3001234567", pass, "Paseador Juan"));

        db.getMascotas().add(new Mascota("m1", "u1", "Milo", "Perro", "Golden retriever"));
        db.getMascotas().add(new Mascota("m2", "u1", "Luna", "Gato", "Criolla"));
        db.getMascotas().add(new Mascota("m3", "u2", "Toby", "Perro", "Beagle"));

        db.getServicios().add(new Servicio("s1", "p1", "Baño completo", "Baño y peluquería", 35000, "1 hora", "Chapinero",
                "Baño con shampoo hipoalergénico, secado y cepillado, corte de uñas y limpieza de oídos"));
        db.getServicios().add(new Servicio("s2", "p1", "Corte de uñas", "Baño y peluquería", 15000, "20 min", "Chapinero", "Corte y limado de uñas"));
        db.getServicios().add(new Servicio("s3", "p2", "Consulta general", "Veterinaria", 60000, "30 min", "Suba", "Revisión general, peso y plan de vacunas"));
        db.getServicios().add(new Servicio("s4", "p3", "Paseo de 1 hora", "Paseo", 20000, "1 hora", "Usaquén", "Recogida en casa, paseo en parque y agua"));
        db.getServicios().add(new Servicio("s5", "p2", "Guardería de día", "Guardería", 45000, "8 horas", "Kennedy", "Cuidado de 8 a. m. a 4 p. m., juego y comida"));

        LocalDate hoy = LocalDate.now();
        db.getReservas().add(new Reserva("r1", "s1", "u2", "p1", "m3", hoy.plusDays(2), "11:00 a. m."));
        Reserva pasada = new Reserva("r2", "s4", "u1", "p3", "m1", hoy.minusDays(5), "4:00 p. m.");
        pasada.aceptar();
        pasada.completar();
        db.getReservas().add(pasada);

        db.getCalificaciones().add(new Calificacion("c1", "x1", "s1", "u2", 5, "Muy buen trato con mis perros, llegaron felices."));
        db.getCalificaciones().add(new Calificacion("c2", "x2", "s3", "u2", 4, "Atención clara y puntual."));
        db.getCalificaciones().add(new Calificacion("c3", "x3", "s4", "u2", 5, "Toby volvió cansado y feliz."));
        return db;
    }
}
