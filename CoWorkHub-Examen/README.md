# CoWorkHub — Proyecto completo (backend + frontend)

Proyecto de gestión de coworking. Esta entrega contiene el backend Spring Boot y el frontend HTML/CSS/JavaScript dentro de **una sola carpeta de proyecto**. El frontend también se empaqueta dentro de Spring Boot cuando se construye con Docker, por lo que la aplicación completa se abre desde una sola dirección.

## Estructura

```text
CoWorkHub-Completo/
├── backend/                 # Java 21, Spring Boot, Maven, JPA, Security, JWT
│   ├── pom.xml
│   ├── Dockerfile
│   ├── src/
│   ├── docs/
│   ├── postman/
│   └── scripts/
├── frontend/                # HTML, CSS y JavaScript fuente
│   ├── index.html
│   ├── css/styles.css
│   └── js/app.js, config.js
├── docker-compose.yml       # Levanta MySQL y la aplicación completa
└── README.md
```

## Requisitos para ejecutar

- Docker Desktop instalado y abierto.
- Virtualización de hardware habilitada en BIOS/UEFI (Intel VT-x o AMD-V/SVM).
- Puertos `3306` y `8080` disponibles.
- Conexión a Internet la primera vez para descargar imágenes y dependencias.

No necesitas instalar Java, Maven ni MySQL para la ejecución recomendada con Docker: Maven y Java 21 se usan dentro de la construcción del contenedor.

## Ejecutar TODO el proyecto con Docker

1. Descomprime `CoWorkHub-Completo.zip`.
2. Abre la carpeta principal `CoWorkHub-Completo`.
3. En esa carpeta, haz clic en la barra de dirección del Explorador de Windows, escribe `powershell` y presiona Enter.
4. En la ventana de PowerShell ejecuta:

   ```powershell
   docker compose up --build
   ```

5. Espera a que MySQL esté saludable y Spring Boot termine de iniciar. La primera construcción puede tardar porque descarga las imágenes y dependencias.
6. Abre la interfaz web:

   **http://localhost:8080/**

   El frontend se sirve desde Spring Boot. No necesitas abrir Live Server para utilizar la aplicación integrada.

7. La documentación Swagger está en:

   **http://localhost:8080/doc/swagger-ui.html**

8. El estado del backend está en:

   **http://localhost:8080/actuator/health**

   Debe responder `{"status":"UP"}` cuando la API esté lista.

### Usuarios de demostración

| Usuario | Contraseña | Rol |
|---|---|---|
| `admin` | `password` | ADMIN |
| `recepcion` | `password` | RECEPTIONIST |
| `ana` | `password` | MEMBER |
| `luis` | `password` | MEMBER |

Son credenciales de desarrollo académico; no se deben usar en producción.

## Abrir y editar el código

- **Backend:** abre la carpeta `backend` como proyecto Maven en IntelliJ IDEA.
- **Frontend:** abre la carpeta `frontend` en Visual Studio Code. Los archivos editables son `index.html`, `css/styles.css` y `js/app.js` / `js/config.js`.

Al ejecutar con Docker, el `backend/Dockerfile` copia los archivos de `frontend/` a los recursos estáticos de Spring Boot y los empaqueta en el JAR. Por eso, después de editar HTML/CSS/JS, vuelve a construir la aplicación:

```powershell
docker compose up --build
```

### Vista previa del frontend con Live Server (opcional)

Si deseas trabajar el frontend por separado, abre `frontend/index.html` con la extensión Live Server de VS Code. Normalmente se abrirá en `http://127.0.0.1:5500`. La configuración CORS ya está integrada en `backend/src/main/java/com/coworkhub/config/SecurityConfig.java` y permite los puertos 5500 a 5503 en `localhost` y `127.0.0.1`. El backend debe seguir activo en `http://localhost:8080`.

El frontend usa por defecto `http://localhost:8080` como URL de la API. En el formulario de inicio de sesión también puedes cambiar la dirección si fuera necesario.

## Detener el proyecto

En la terminal donde se ejecuta Docker, presiona `Ctrl + C`. Luego, desde la carpeta raíz, ejecuta:

```powershell
docker compose down
```

Esto detiene y elimina los contenedores, pero conserva los datos del volumen. Para borrar también la base de datos y volver a cargar los datos iniciales en el próximo arranque:

```powershell
docker compose down -v
```

**Atención:** `down -v` borra los datos guardados en MySQL.

## Solución de problemas

- **Virtualization is disabled in firmware:** activa `Intel Virtualization Technology (VT-x)` en la BIOS de la placa Intel o `SVM Mode / AMD-V` en una placa AMD. Guarda cambios y reinicia Windows. Docker Desktop no puede activar esta opción por ti.
- **El puerto 3306 está ocupado:** detén el otro servicio MySQL o cambia el puerto publicado en `docker-compose.yml` (lado izquierdo de `3306:3306`). La URL interna del contenedor `mysql:3306` no se cambia.
- **El puerto 8080 está ocupado:** cierra la aplicación que lo utiliza o cambia el puerto publicado `8080:8080`; recuerda utilizar el nuevo puerto para entrar a la aplicación.
- **Cambiaste archivos del frontend y no ves los cambios:** reconstruye con `docker compose up --build` y recarga el navegador con `Ctrl + F5`.
- **No conecta desde Live Server:** utiliza un puerto permitido (5500–5503), confirma que el backend esté activo y que el valor de URL de API sea `http://localhost:8080`.

## Pruebas y documentación del backend

- Colección Postman: `backend/postman/CoWorkHub-14-escenarios.postman_collection.json`.
- Entorno Postman: `backend/postman/CoWorkHub-local.postman_environment.json`.
- OpenAPI exportado: `backend/docs/openapi.json`.
- Lista de comprobación de requisitos: `backend/docs/rubrica-checklist.md`.

La base de datos es de demostración y se reinicia al crear el esquema porque `spring.jpa.hibernate.ddl-auto=create` está configurado para la evaluación académica.

## Estado de verificación de esta entrega

Se integraron los archivos de backend y frontend en una carpeta raíz, se ajustó CORS en la configuración real de Spring Security y se cambió la construcción Docker para incluir la interfaz web en el JAR de Spring Boot. Se verifican la presencia de archivos, referencias HTML/CSS/JS, configuración JSON y estructura ZIP. En este entorno de preparación no están instalados Docker ni Maven, por lo que no fue posible levantar los contenedores ni ejecutar una compilación Maven real. La primera ejecución debe probarse en un equipo con Docker Desktop y virtualización habilitada.
