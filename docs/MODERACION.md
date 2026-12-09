# Moderación y verificación de publicaciones

## Política de Patitas

- Cualquier usuario autenticado puede enviar una publicación.
- Toda publicación nueva nace con estado `PENDING_REVIEW`.
- Solo un administrador activo o una protectora con verificación vigente puede aprobar o rechazar.
- El autor de una publicación no puede moderar su propia publicación.
- Solo las publicaciones `APPROVED` aparecen en el catálogo público.
- Las decisiones deben guardar revisor, fecha, decisión y motivo de rechazo.

## Roles sugeridos

- `USER`: crea y consulta sus publicaciones.
- `VERIFIED_SHELTER`: puede moderar publicaciones cuando su verificación está vigente.
- `ADMIN`: puede moderar publicaciones y verificar protectoras.

La verificación de una protectora debe ser un proceso separado: envío de documentación, revisión por un administrador y registro de estado, fecha y responsable. No se debe confiar en un rol enviado por la aplicación cliente.

## Estados de publicación

- `PENDING_REVIEW`
- `APPROVED`
- `REJECTED`
- `NEEDS_CHANGES`

## Reglas obligatorias del servidor

1. Validar el token de autenticación en cada operación de moderación.
2. Consultar el rol y el estado actual de verificación desde la base de datos del servidor.
3. Rechazar solicitudes de usuarios comunes y de protectoras no verificadas o suspendidas.
4. Impedir que el autor modere su propia publicación.
5. Registrar una auditoría inmutable de cada decisión.
6. Filtrar el catálogo público para devolver únicamente publicaciones aprobadas.

## Estado de la implementación actual

El panel incluido en la app es una maqueta local para probar el flujo visual de aprobación y rechazo. Los perfiles, la cola y las decisiones todavía no se guardan en un servidor ni están protegidos por autenticación. Antes de publicar la app se debe implementar la autorización anterior en backend; ocultar botones o seleccionar un tipo de revisor en Android no es una medida de seguridad.
