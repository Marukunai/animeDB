# animeDB

API REST en Spring Boot que da servicio a [animeApp](https://github.com/Marukunai/animeApp) (cliente Android): catálogo de anime, usuarios, favoritos y episodios/vídeos.

Proyecto académico (trabajo en grupo, curso 2DAM, paquete `grupo4.anime`) usado también como pieza de portfolio.

## Stack

- **Java 17** + **Spring Boot 3.4.3** (`spring-boot-starter-web`, `-data-jpa`, `-jdbc`)
- **MySQL** como base de datos
- Persistencia **mixta**: la mayoría de entidades (Anime, Usuario, Favorito) se acceden con `JdbcTemplate`/`NamedParameterJdbcTemplate` llamando a **procedimientos almacenados** (`files/Procedures.sql`); `Video` usa **Spring Data JPA** (`JpaRepository`) combinado con una interfaz `VideoRepositoryCustom` para las operaciones que necesitan SQL a mano.
- **Lombok**
- Capas: `controller` → `service` → (`dao` para mapear a DTO) → `repository` → `model`

## Estructura

```
src/main/java/grupo4/anime/
├── controller/   Endpoints REST (Anime, Usuario, Favorito, Video, HelloWorld)
├── service/      Lógica de negocio, orquesta repository + dao
├── dao/          Mapeo Entidad -> DTO (no acceso a datos, a pesar del nombre)
├── repository/   Acceso a datos: stored procedures (JdbcTemplate) o JPA (Video)
├── model/        Entidades (Anime, Usuario, Favorito, Video)
└── dto/          Objetos expuestos por la API (sin campos sensibles como password)
src/main/resources/
├── application.properties   Configuración de datasource
└── *.svg                    Mockups de las pantallas de animeApp
files/
├── script.sql        Esquema + datos de partida (animes, users, favorite, videos...)
├── Procedures.sql     Procedimientos almacenados usados por los repositories
└── animeDB.yml        docker-compose para levantar MySQL en local
```

> Nota de nomenclatura: la carpeta `dao/` no sigue el significado habitual de DAO (acceso a datos) — aquí solo convierte `Model` a `DTO`. El acceso real a la base de datos vive en `repository/`.

## Endpoints principales

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/animes` | Lista todos los animes |
| GET | `/animes/{id}` | Anime por id |
| POST | `/animes` | Crea un anime |
| PUT | `/animes/{id}` | Actualiza un anime |
| DELETE | `/animes/{id}` | Elimina un anime |
| GET | `/usuarios` | Lista usuarios |
| GET | `/usuarios/{id}` | Usuario por id |
| POST | `/usuarios` | Crea usuario (registro) |
| PUT | `/usuarios/{id}` | Actualiza usuario |
| DELETE | `/usuarios/{id}` | Elimina usuario |
| POST | `/usuarios/login` | Login por email + password (query params) |
| GET | `/usuarios/search?text=` | Búsqueda de usuarios por patrón |
| GET | `/favoritos/{userId}` | Favoritos de un usuario |
| POST | `/favoritos/add?userId=&animeId=` | Añade un favorito |
| DELETE | `/favoritos/remove/{userId}/{animeId}` | Elimina un favorito |
| GET | `/videos/anime/{idAnime}` | Episodios de un anime |
| GET | `/helloWorld` | Endpoint de comprobación |

## Cómo ejecutarlo

1. Levantar MySQL. La forma más rápida es con el `docker-compose` incluido:
   ```
   docker compose -f files/animeDB.yml up -d
   ```
2. Copiar `src/main/resources/application.properties.example` a `src/main/resources/application.properties` y ajustar usuario/contraseña si has cambiado los del `docker-compose`.
3. Cargar el esquema y los datos: ejecutar `files/script.sql` y luego `files/Procedures.sql` contra la base de datos `anime` (por ejemplo desde MySQL Workbench o `mysql -u user -p anime < files/script.sql`).
4. Arrancar la app: `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). Escucha en el puerto 8080.

## Cosas a saber / posibles mejoras

- **Credenciales de base de datos**: hasta ahora estaban hardcodeadas y commiteadas en `application.properties` (usuario/contraseña de un MySQL de desarrollo). Se ha movido a variables de entorno con `application.properties.example` como plantilla — ver sección de ejecución.
- **Desajuste de rutas con el cliente Android**: `animeApp` llama a `POST /login` y `POST /register`, pero aquí los endpoints reales son `POST /usuarios/login` y `POST /usuarios`. Hay que alinear uno de los dos lados para que el login/registro funcionen de punta a punta.
- **`FavoritoController`**: los métodos `addFavorite`/`removeFavorite` declaran la ruta con variables de path (`/remove/{userId}/{animeId}`) pero los parámetros del método están anotados como `@RequestParam` en vez de `@PathVariable` — con la firma actual, Spring espera `?userId=&animeId=` como query params en vez de leerlos de la URL.
- Las contraseñas se guardan y comparan en texto plano (sin hash) — aceptable para uso académico, no para producción.
- La carpeta `dao/` es en realidad una capa de mapeo, no de acceso a datos; renombrarla a `mapper/` sería más claro.

## Repos relacionados

- Cliente Android: [animeApp](https://github.com/Marukunai/animeApp)
