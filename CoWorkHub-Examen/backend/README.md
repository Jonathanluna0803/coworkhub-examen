# CoWorkHub — Backend Spring Boot

El backend forma parte del proyecto completo. Para ejecutar backend + MySQL + frontend, sigue las instrucciones del archivo `../README.md` y ejecuta `docker compose` desde la carpeta raíz del proyecto.

Tecnologías: Java 21, Spring Boot, Maven, Spring Data JPA, MySQL 8.4, Spring Security, JWT, BCrypt, Validation, Actuator y Springdoc OpenAPI.

Para abrir el backend en IntelliJ IDEA, selecciona esta carpeta (`backend`) como proyecto Maven. La ejecución integrada recomendada para evaluación es mediante el Docker Compose de la carpeta raíz.

Credenciales de demostración: `admin/password`, `recepcion/password`, `ana/password`, `luis/password`.

## Examen B — Reporte de incidencias

El backend incluye el módulo de incidencias. Un miembro autenticado puede registrar una incidencia para una reserva propia en estado `CONFIRMED` o `COMPLETED`, y cada reserva admite una sola incidencia. Administración y recepción pueden consultar el listado y el resumen por tipo de cada sala.

- `POST /api/reservas/{id}/incidencia`
- `GET /api/salas/{id}/incidencias`
- `GET /api/salas/{id}/incidencias/resumen`

La colección de Postman con los ocho escenarios de aceptación está en `backend/postman/CoWorkHub-Examen-B.postman_collection.json`. El usuario de demostración adicional es `maria/password`.

Para ejecutar los ocho casos del Examen B, importa la colección `postman/CoWorkHub-Examen-B.postman_collection.json`. Inicia sesión en `/auth/login` con `admin/password`, `ana/password` y `maria/password`, y copia los JWT en las variables `adminToken`, `memberToken` y `mariaToken` de la colección. La reserva 8 permite probar el primer reporte; la reserva 3 pertenece a Maria y está CANCELLED.
