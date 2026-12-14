# PetCare – Prototipo en Java (Proyecto de Software)

Implementación del prototipo funcional de PetCare en **Java 17+** (lenguaje orientado a objetos), sin librerías externas.

## Cómo ejecutarlo
1. Instalar el JDK 17 o superior.
2. En esta carpeta ejecutar `ejecutar.bat` (Windows) o `./ejecutar.sh` (Mac/Linux).
3. Abrir http://localhost:8080

Cuentas de prueba (contraseña `123456`): `laura@petcare.co` (dueño), `carolina@petcare.co` (proveedor).
Los datos se guardan en `petcare.dat`; si se borra, se vuelven a crear los datos de demostración.
Los correos (avisos y recordatorios) se muestran en la consola del servidor.

## Estructura (capas)
```
src/petcare/
├── App.java                  Punto de entrada: arma las capas y arranca el servidor
├── modelo/                   Clases del dominio
│   ├── Usuario (abstracta) ← Dueno, Proveedor   (herencia y polimorfismo)
│   ├── Rol, EstadoReserva    (enumeraciones)
│   ├── Mascota, Servicio, Reserva, Calificacion
├── datos/
│   ├── Persistencia (interfaz) ← PersistenciaArchivo
│   ├── BaseDatos, DatosIniciales
├── servicios/                Reglas de negocio (historias de usuario)
│   ├── ServicioBase (abstracta) ← UsuarioServicio, CatalogoServicio, ReservaServicio
│   ├── Notificador (interfaz) ← NotificadorConsola
├── web/                      ServidorWeb (API REST) y Peticion
└── util/                     Json, Seguridad (SHA-256), ValidacionException
web/index.html                Interfaz (HTML, CSS, JS) que consume la API
```

## API REST
| Método | Ruta | Historia |
|---|---|---|
| POST | /api/registro | HU01 |
| POST | /api/login | HU02 |
| POST | /api/servicios, /api/servicios/estado | HU03 |
| POST | /api/estado | HU04, HU05 |
| POST | /api/reservas | HU06 |
| POST | /api/reservas/responder | HU07 |
| POST | /api/calificaciones | HU09 |
| (tarea diaria) | ReservaServicio.enviarRecordatorios | HU08 |
