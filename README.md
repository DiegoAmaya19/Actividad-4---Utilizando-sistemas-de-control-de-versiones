# Backend App Juegos

API REST en Java 21 con Spring Boot, JPA y PostgreSQL para la gestión de usuarios, productos, categorías, proveedores y pedidos de una tienda de juegos.

## Requisitos

- Java 21 o superior
- PostgreSQL 14 o superior
- Git

No es necesario instalar Maven, el proyecto incluye el Maven Wrapper (`mvnw`).

## Instalación

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/DiegoAmaya19/Actividad-4---Utilizando-sistemas-de-control-de-versiones.git
   cd Actividad-4---Utilizando-sistemas-de-control-de-versiones/Backend
   ```

2. Crear la base de datos en PostgreSQL:

   ```sql
   CREATE DATABASE "App_Hard_Soft_Games";
   ```

3. Configurar las variables de entorno (ver la siguiente sección).

## Variables de entorno

El proyecto no guarda credenciales en el código. Antes de ejecutarlo se deben definir estas variables:

| Variable      | Descripción                    | Valor por defecto     |
|---------------|--------------------------------|-----------------------|
| `DB_HOST`     | Servidor de PostgreSQL         | `localhost`           |
| `DB_PORT`     | Puerto de PostgreSQL           | `5432`                |
| `DB_NAME`     | Nombre de la base de datos     | `App_Hard_Soft_Games` |
| `DB_USER`     | Usuario de la base de datos    | `postgres`            |
| `DB_PASSWORD` | Contraseña de la base de datos | Ninguno (obligatoria) |

### Opción 1: archivo .env (recomendada)

1. Entrar a la carpeta `Backend`.
2. Copiar el archivo de ejemplo:

   ```bash
   cp .env.example .env
   ```

3. Abrir `.env` y escribir la contraseña real en `DB_PASSWORD`.

El archivo `.env` está en el `.gitignore`, por lo que nunca se sube al repositorio.

### Opción 2: variables del sistema

En PowerShell (Windows):

```powershell
$env:DB_PASSWORD = "tu_contraseña"
```

En Linux o macOS:

```bash
export DB_PASSWORD=tu_contraseña
```

## Ejecutar el proyecto

Desde la carpeta `Backend`:

```bash
./mvnw spring-boot:run
```

En Windows (cmd o PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

La API queda disponible en `http://localhost:8080`. En la carpeta `Backend/http` hay archivos `.http` con ejemplos de peticiones para cada recurso.

### Endpoints principales

| Recurso     | Ruta base               |
|-------------|-------------------------|
| Usuarios    | `/api/users`            |
| Productos   | `/api/products`         |
| Categorías  | `/api/categoryproduct`  |
| Proveedores | `/api/supplier`         |
| Pedidos     | `/api/orders`           |

Los listados `all` están paginados y aceptan los parámetros `page` y `size`. Por ejemplo:

```
GET /api/users/view/all?page=0&size=5
```

## Pruebas

Desde la carpeta `Backend`:

```bash
./mvnw test
```

Las pruebas usan una base de datos H2 en memoria, por lo que no necesitan PostgreSQL ni variables de entorno.

- `AppJuegosApplicationTests`: verifica que la aplicación arranca correctamente.
- `UserServiceImplTest`: pruebas unitarias del servicio de usuarios con Mockito (búsquedas, paginación, creación y eliminación).
