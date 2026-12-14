package petcare.servicios;

import petcare.datos.BaseDatos;
import petcare.datos.Persistencia;
import petcare.modelo.*;
import petcare.util.Seguridad;
import petcare.util.ValidacionException;

/** HU01 Registro, HU02 Inicio de sesión y registro de mascotas. */
public class UsuarioServicio extends ServicioBase {

    public UsuarioServicio(BaseDatos db, Persistencia persistencia) {
        super(db, persistencia);
    }

    public Usuario registrar(Rol rol, String nombre, String negocio, String email, String telefono,
                             String password, boolean autorizaDatos) {
        new ValidacionException.Acumulador()
                .si(vacio(nombre), "nom", "Escribe tu nombre.")
                .si(rol == Rol.PROVEEDOR && vacio(negocio), "neg", "Escribe el nombre de tu negocio.")
                .si(vacio(email) || !email.matches("^\\S+@\\S+\\.\\S+$"), "em", "Escribe un correo válido.")
                .si(!vacio(email) && db.usuarioPorEmail(email).isPresent(), "em", "Este correo ya está registrado.")
                .si(password == null || password.length() < 6, "pw", "La contraseña debe tener mínimo 6 caracteres.")
                .si(!autorizaDatos, "ok", "Debes autorizar el tratamiento de datos para continuar (Ley 1581 de 2012).")
                .lanzarSiHay();

        String id = Seguridad.nuevoId();
        String hash = Seguridad.sha256(password);
        Usuario nuevo = (rol == Rol.PROVEEDOR)
                ? new Proveedor(id, nombre.trim(), email, telefono, hash, negocio.trim())
                : new Dueno(id, nombre.trim(), email, telefono, hash);
        db.getUsuarios().add(nuevo);
        guardar();
        return nuevo;
    }

    /** El mensaje de error es el mismo para correo o contraseña, para no dar pistas. */
    public Usuario iniciarSesion(String email, String password) {
        String hash = Seguridad.sha256(password == null ? "" : password);
        return db.usuarioPorEmail(email == null ? "" : email)
                .filter(u -> u.validarPassword(hash))
                .orElseThrow(() -> new ValidacionException("login", "Correo o contraseña incorrectos."));
    }

    public Mascota agregarMascota(String duenoId, String nombre, String especie, String raza) {
        Usuario u = usuarioExistente(duenoId);
        if (u.getRol() != Rol.DUENO) throw new ValidacionException("rol", "Solo los dueños registran mascotas.");
        if (vacio(nombre)) throw new ValidacionException("mNom", "Escribe el nombre de la mascota.");
        Mascota m = new Mascota(Seguridad.nuevoId(), duenoId, nombre.trim(), especie, vacio(raza) ? "Criollo" : raza.trim());
        db.getMascotas().add(m);
        guardar();
        return m;
    }
}
