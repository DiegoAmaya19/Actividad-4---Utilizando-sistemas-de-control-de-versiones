# Historias de Usuario: Backend App Juegos

**Asignatura:** Mantenimiento de Software
**Actividad 4:** Utilizando sistemas de control de versiones
**Proyecto:** API REST en Java 21 + Spring Boot (JPA, PostgreSQL, MapStruct, Lombok)
**Repositorio:** https://github.com/DiegoAmaya19/Actividad-4---Utilizando-sistemas-de-control-de-versiones

---

## Resumen

| # | Historia | Tipo de mantenimiento | Rama sugerida | Responsable |
|---|----------|-----------------------|---------------|-------------|
| 1 | Validación de datos y manejo de errores | Correctivo | `feature/validacion-errores` | |
| 2 | Cifrado de contraseñas de usuarios | Perfectivo | `feature/cifrado-password` | |
| 3 | Paginación en los listados | Perfectivo | `feature/paginacion` | |
| 4 | Configuración segura por variables de entorno | Adaptativo | `feature/variables-entorno` | |
| 5 | Documentación y pruebas automáticas | Preventivo | `feature/documentacion-pruebas` | |

---

## HU-01: Validación de datos y manejo de errores

**Tipo:** Correctivo

**Como** usuario de la API,
**quiero** recibir mensajes de error claros y con el código HTTP correcto cuando envío datos inválidos,
**para** saber exactamente qué campo debo corregir.

**Contexto del código:**
- En `UserRequestDTO` el patrón del `username` es `^[a-zA-Z1-9]{2,50}$`, que no permite el dígito `0`.
- En `GlobalExceptionHandler` el `RuntimeException` responde `500` para casi cualquier error.
- La URL del campo `type` está mal escrita (`htpps://...`).

### Criterios de aceptación

- [ ] El `username` acepta los dígitos del 0 al 9.
- [ ] Los errores de validación (`@Valid`) responden `400` e indican qué campo falló y por qué.
- [ ] Se corrige la URL `htpps://` en las respuestas de error.
- [ ] Los errores del cliente ya no se devuelven como `500`.

---

## HU-02: Cifrado de contraseñas de usuarios

**Tipo:** Perfectivo

**Como** administrador del sistema,
**quiero** que las contraseñas se guarden cifradas en la base de datos,
**para** proteger la información de los usuarios si la base de datos se filtra.

**Contexto del código:**
- `UserServiceImpl.create` guarda la contraseña tal como llega; el propio código tiene el comentario "En este punto se puede encriptar la contraseña".

### Criterios de aceptación

- [ ] Al registrar o actualizar un usuario, la contraseña se guarda con hash (por ejemplo BCrypt).
- [ ] Ninguna respuesta de la API devuelve la contraseña.
- [ ] La validación de longitud (8 a 15 caracteres) se hace sobre la contraseña original, antes de cifrarla.

---

## HU-03: Paginación en los listados

**Tipo:** Perfectivo

**Como** usuario del sistema,
**quiero** paginar los listados de usuarios, productos, proveedores y pedidos,
**para** que las consultas sean rápidas aunque haya muchos registros.

**Contexto del código:**
- Endpoints como `/api/users/view/all`, `/api/products/all` y `/api/supplier/all` devuelven todos los registros en una sola respuesta.

### Criterios de aceptación

- [ ] Los endpoints `all` aceptan los parámetros `page` y `size`.
- [ ] La respuesta incluye el total de registros y el total de páginas.
- [ ] Si no se envían parámetros, se usa un valor por defecto razonable.

---

## HU-04: Configuración segura por variables de entorno

**Tipo:** Adaptativo

**Como** desarrollador,
**quiero** que ninguna credencial quede escrita en el código,
**para** poder desplegar el proyecto en distintos ambientes sin exponer claves.

**Contexto del código:**
- `application.properties` ya usa variables (`DB_USER`, `DB_PASSWORD`, etc.), pero deja una contraseña por defecto escrita en el archivo.

### Criterios de aceptación

- [ ] Se elimina el valor por defecto de `DB_PASSWORD` en `application.properties`.
- [ ] Se crea un archivo `.env.example` con las variables necesarias, sin valores reales.
- [ ] El archivo `.env` queda registrado en el `.gitignore`.
- [ ] El README explica cómo definir las variables antes de ejecutar.

---

## HU-05: Documentación y pruebas automáticas

**Tipo:** Preventivo

**Como** nuevo integrante del equipo,
**quiero** un README con instrucciones claras y pruebas automáticas de la lógica principal,
**para** entender el proyecto rápido y detectar errores antes de que lleguen a producción.

**Contexto del código:**
- El repositorio no tiene README y solo existe la clase de prueba `AppJuegosApplicationTests`.

### Criterios de aceptación

- [ ] Existe un `README.md` con requisitos (Java 21, PostgreSQL), instalación, variables de entorno y forma de ejecutar.
- [ ] Hay pruebas unitarias para al menos un servicio (por ejemplo `UserServiceImpl` o `ProductServiceImpl`).
- [ ] Las pruebas se ejecutan correctamente con `./mvnw test`.

---

## Flujo de trabajo con Git

```bash
git clone https://github.com/DiegoAmaya19/Actividad-4---Utilizando-sistemas-de-control-de-versiones.git
cd Actividad-4---Utilizando-sistemas-de-control-de-versiones
git checkout -b feature/nombre-de-la-historia
# ... implementar los cambios ...
git status
git add .
git commit -m "Implementa HU-0X: descripción corta"
git push -u origin feature/nombre-de-la-historia
git log --oneline
```
