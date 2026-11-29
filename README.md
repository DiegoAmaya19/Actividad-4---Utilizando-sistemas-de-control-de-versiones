# Backend App Juegos

API REST en Java 21 con Spring Boot, JPA y PostgreSQL.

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
