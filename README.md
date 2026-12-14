# PetCare – MVP

Aplicación web que conecta a dueños de mascotas con veterinarias, peluquerías, paseadores y guarderías en Bogotá.
Proyecto de Análisis y Diseño de Sistemas – Corporación Universitaria Iberoamericana.

**Sitio:** https://barera14.github.io/PetCare/

## Funcionalidad principal
Flujo completo de reserva entre dueño y proveedor:
1. Registro (dueño o proveedor) con autorización de datos (Ley 1581 de 2012) e inicio de sesión.
2. Búsqueda por tipo de servicio, zona y nombre.
3. Detalle del servicio con precio, duración, qué incluye y opiniones.
4. Solicitud de reserva (mascota, fecha y hora).
5. El proveedor acepta, rechaza y marca como completada.
6. El dueño ve el estado y califica una sola vez después del servicio.

## Cuentas de prueba (contraseña `123456`)
- Dueño: `laura@petcare.co`
- Proveedor: `carolina@petcare.co`

## Tecnología
- HTML5, CSS3 y JavaScript (sin librerías).
- Persistencia en el navegador con `localStorage` (JSON): usuarios, mascotas, servicios, reservas y calificaciones.
- Contraseñas cifradas con SHA-256.
- Guía de estilos de Figma: primario `#183A47`, acento `#F4C542`, Nunito + Inter.

## Historias de usuario implementadas
| ID | Historia | Sprint | Estado |
|----|----------|--------|--------|
| HU01 | Registro | 1 | Hecho |
| HU02 | Inicio de sesión | 1 | Hecho |
| HU03 | Publicar servicio | 1 | Hecho |
| HU04 | Buscar | 2 | Hecho |
| HU05 | Ver detalle | 2 | Hecho |
| HU06 | Reservar | 2 | Hecho |
| HU07 | Aceptar o rechazar | 2 | Hecho |
| HU08 | Recordatorio por correo | 3 | Parcial (aviso en pantalla) |
| HU09 | Calificar | 3 | Hecho |
