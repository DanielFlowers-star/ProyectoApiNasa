# SpaceImagesApi (NetBeans + Maven)

Proyecto web Java EE (Servlet/JSP) para gestionar una **galería personal** con imágenes de la NASA APOD.
Cumple la estructura solicitada en el taller y CRUD completo contra MySQL.

## Requisitos
- JDK 8+
- NetBeans (o IntelliJ/Eclipse) con soporte Maven
- Servidor: Apache Tomcat 8+
- MySQL 8+
- Clave de API de NASA (https://api.nasa.gov/) — usar `DEMO_KEY` para pruebas

## Configuración rápida
1. Cree la BD:
   ```sql
   SOURCE database.sql;
   ```
2. Configure variables de entorno antes de iniciar el servidor:
   - `DB_URL` (ej: `jdbc:mysql://localhost:3306/space_images?useSSL=false`)
   - `DB_USER` (ej: `root`)
   - `DB_PASS` (su contraseña)
   - `NASA_API_KEY` (opcional; por defecto usa `DEMO_KEY`)

3. Importe el proyecto en NetBeans como *Proyecto con POM existente*
4. Ejecute con Tomcat. Abra: `http://localhost:8080/SpaceImagesApi/`

## Endpoints (Servlet)
- `GET /spaceimage?action=getAll`
- `GET /spaceimage?action=getById&id={id}`
- `GET /spaceimage?action=search&query={q}`
- `GET /spaceimage?action=getExternal&date=YYYY-MM-DD` (consulta APOD)
- `POST /spaceimage?action=create`
- `POST /spaceimage?action=update&id={id}`
- `DELETE /spaceimage?id={id}`

## Frontend
- `index.jsp` con Bootstrap 5, DataTables y SweetAlert2
- `js/app.js` maneja eventos, consulta APOD y CRUD

## Notas
- Si ve errores de CORS al consultar APOD desde el servidor, use el Servlet `getExternal` (ya implementado) como proxy.
- DataTables se carga vía CDN.
- Clase de conexión toma credenciales de **variables de entorno**, buenas prácticas para no exponer secretos.

## Postman
Importe `Postman_Collection_SpaceImagesApi.json` y defina la variable `base`.

---
Creado 2025-11-12 18:03 .
