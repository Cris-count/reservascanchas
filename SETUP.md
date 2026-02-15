# API Reserva de Canchas - Configuración y Pruebas

## 1. Base de Datos PostgreSQL

### Crear la base de datos

1. Conéctate a PostgreSQL con pgAdmin o `psql`
2. Crea la base de datos:

```sql
CREATE DATABASE reserva_canchas;
```

### Configurar credenciales

Edita `src/main/resources/application.properties` y ajusta si es necesario:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/reserva_canchas
spring.datasource.username=postgres
spring.datasource.password=tu_password
```

## 2. Migraciones Flyway

Las migraciones se ejecutan automáticamente al arrancar la aplicación. Se crean las tablas:

- **users**: id, email, password, role
- **cancha**: id, nombre, tipo, disponible
- **reserva**: id, cancha_id, user_id, fecha, hora (con FK a users y cancha)

Los archivos están en `src/main/resources/db/migration/`:
- `V1__create_users_table.sql`
- `V2__create_canchas_table.sql`
- `V3__create_reservas_table.sql`

## 3. Ejecutar la aplicación

Desde IntelliJ: ejecuta `ReservacanchasApplication.java`

O desde terminal (con JDK en PATH):

```bash
.\mvnw.cmd spring-boot:run
```

La API estará disponible en: `http://localhost:8080`

## 4. Pruebas con Postman

### Importar la colección

1. Abre Postman
2. File → Import → Selecciona `postman/ReservaCanchas_API.postman_collection.json`

### Datos de ejemplo (se cargan al primer arranque)

- **Admin:** `admin@reservacanchas.com` / `admin123`
- **Usuario:** `user@example.com` / `user123`
- **Canchas:** 3 creadas (Fútbol 5, Fútbol 11, Tenis) con id 1, 2, 3

### Flujo de pruebas

1. **Login Admin** o **Login User** (POST `/api/auth/login`)
   - Admin: `{"email": "admin@reservacanchas.com", "password": "admin123"}`
   - User: `{"email": "user@example.com", "password": "user123"}`
   - El script guarda el token en la variable `token`

2. **Registrar Usuario** (POST `/api/auth/register`)
   - Body: `{"email": "nuevo@example.com", "password": "password123", "role": "USER"}`
   - Roles válidos: `USER`, `ADMIN`

3. **Ruta protegida** (GET `/api/reservas/mias`)
   - En Headers debe ir: `Authorization: Bearer {{token}}`
   - Devuelve las reservas del usuario autenticado

### Variable `token`

Tras ejecutar "Login Usuario", el token se guarda automáticamente en la variable de colección `token` y se usa en las peticiones que usan `Bearer {{token}}`.

## 5. Endpoints disponibles

| Método | Ruta | Descripción | Autenticación |
|--------|------|-------------|---------------|
| POST | /api/auth/register | Registrar usuario | No |
| POST | /api/auth/login | Login, devuelve JWT | No |
| GET | /api/reservas/mias | Mis reservas | USER/ADMIN |
| GET | /api/reservas | Todas las reservas | USER/ADMIN |
| POST | /api/reservas | Crear reserva | USER/ADMIN |
| GET | /api/canchas | Listar canchas | Solo ADMIN |
| POST | /api/canchas | Crear cancha | Solo ADMIN |

## 6. Verificación de logs

Al arrancar deberías ver:

- Migraciones Flyway aplicadas
- Consultas SQL con `show-sql=true`
- Errores de autenticación si el token es inválido
