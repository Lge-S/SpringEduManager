# SpringEduManager

Plataforma web educativa desarrollada con **Spring Boot 3.2** como parte del **Módulo 6: Desarrollo de aplicaciones JEE con Spring Framework** — UNTEC Bootcamp.

---

## Arquitectura del proyecto

```
SpringEduManager/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/untec/edumanager/
    │   │   ├── SpringEduManagerApplication.java   ← Punto de entrada
    │   │   ├── model/                             ← ENTIDADES JPA
    │   │   │   ├── Estudiante.java
    │   │   │   ├── Curso.java
    │   │   │   ├── Inscripcion.java
    │   │   │   ├── Evaluacion.java
    │   │   │   ├── Nota.java
    │   │   │   └── AppUser.java
    │   │   ├── repository/                        ← SPRING DATA JPA
    │   │   │   ├── EstudianteRepository.java
    │   │   │   ├── CursoRepository.java
    │   │   │   ├── EvaluacionRepository.java
    │   │   │   ├── NotaRepository.java
    │   │   │   ├── InscripcionRepository.java
    │   │   │   └── AppUserRepository.java
    │   │   ├── service/                           ← LÓGICA DE NEGOCIO
    │   │   │   ├── EstudianteService.java
    │   │   │   ├── CursoService.java
    │   │   │   ├── EvaluacionService.java
    │   │   │   └── UserDetailsServiceImpl.java
    │   │   ├── controller/                        ← CONTROLADORES MVC
    │   │   │   ├── HomeController.java
    │   │   │   ├── EstudianteController.java
    │   │   │   ├── CursoController.java
    │   │   │   └── rest/                          ← REST API (Lección 5)
    │   │   │       ├── EstudianteRestController.java
    │   │   │       ├── CursoRestController.java
    │   │   │       └── AuthRestController.java
    │   │   ├── security/                          ← JWT (Lección 5)
    │   │   │   ├── JwtUtil.java
    │   │   │   └── JwtAuthFilter.java
    │   │   └── config/
    │   │       └── SecurityConfig.java            ← Spring Security (Lección 4)
    │   └── resources/
    │       ├── application.properties
    │       ├── data.sql                           ← Datos iniciales
    │       ├── templates/                         ← VISTAS Thymeleaf
    │       │   ├── fragmentos.html
    │       │   ├── dashboard.html
    │       │   ├── auth/login.html
    │       │   ├── estudiantes/{lista,detalle,formulario}.html
    │       │   └── cursos/{lista,detalle,formulario}.html
    │       └── static/css/estilos.css
    └── test/
        └── SpringEduManagerApplicationTests.java
```

---

## Tecnologías y dependencias

| Tecnología             | Versión   | Uso                                      |
|------------------------|-----------|------------------------------------------|
| Spring Boot            | 3.2.4     | Framework principal                      |
| Spring MVC             | 6.x       | Patrón MVC, controladores web            |
| Spring Data JPA        | 3.x       | Repositorios, acceso a datos             |
| Spring Security        | 6.x       | Autenticación, autorización, roles       |
| Thymeleaf              | 3.x       | Motor de plantillas HTML                 |
| H2 Database            | 2.x       | Base de datos embebida en memoria        |
| JJWT                   | 0.11.5    | Generación y validación de tokens JWT    |
| Lombok                 | latest    | Reduce código repetitivo                 |
| JUnit 5                | 5.x       | Pruebas unitarias e integración          |

---

## Requisitos previos

- JDK 17 o superior
- Maven 3.8+

---

## Ejecutar la aplicación

```bash
# Clonar o descomprimir el proyecto
cd SpringEduManager

# Compilar y ejecutar
mvn spring-boot:run

# O bien: generar JAR y ejecutar
mvn clean package
java -jar target/SpringEduManager-1.0.0.jar

# Ejecutar pruebas
mvn test
```

La aplicación estará disponible en: **http://localhost:8080**

---

## Cuentas de acceso

| Usuario | Contraseña      | Rol   | Permisos                                         |
|---------|-----------------|-------|--------------------------------------------------|
| admin   | admin123        | ADMIN | Todo: CRUD completo, consola H2                  |
| prof1   | profesor123     | ADMIN | Todo: CRUD completo                              |
| maria   | estudiante123   | USER  | Lectura: ver cursos, estudiantes, perfil         |
| carlos  | estudiante123   | USER  | Lectura                                          |

---

## Rutas de la aplicación web

| Ruta                         | Método | Rol mínimo | Descripción                        |
|------------------------------|--------|------------|------------------------------------|
| `/login`                     | GET    | Público    | Página de inicio de sesión         |
| `/dashboard`                 | GET    | USER       | Panel principal con estadísticas   |
| `/estudiantes`               | GET    | USER       | Lista de estudiantes               |
| `/estudiantes/{id}`          | GET    | USER       | Perfil y notas del estudiante      |
| `/estudiantes/nuevo`         | GET    | ADMIN      | Formulario nuevo estudiante        |
| `/estudiantes/guardar`       | POST   | ADMIN      | Guarda estudiante                  |
| `/estudiantes/{id}/eliminar` | POST   | ADMIN      | Desactiva estudiante               |
| `/cursos`                    | GET    | USER       | Catálogo de cursos                 |
| `/cursos/{id}`               | GET    | USER       | Detalle del curso con inscritos    |
| `/cursos/nuevo`              | GET    | ADMIN      | Formulario nuevo curso             |
| `/cursos/{id}/inscribir`     | POST   | ADMIN      | Inscribe estudiante en curso       |
| `/logout`                    | GET    | USER       | Cierra sesión                      |
| `/h2-console`                | GET    | ADMIN      | Consola H2 (solo desarrollo)       |

---

## API REST (Lección 5 — con JWT)

### 1. Obtener token JWT

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "admin",
  "roles": "[ROLE_ADMIN]"
}
```

### 2. Usar el token en los endpoints

Incluir el header en cada request:
```
Authorization: Bearer <token>
```

### Endpoints disponibles

| Método | Ruta                      | Rol    | Descripción                |
|--------|---------------------------|--------|----------------------------|
| GET    | `/api/estudiantes`        | USER   | Lista estudiantes          |
| GET    | `/api/estudiantes/{id}`   | USER   | Obtiene estudiante         |
| POST   | `/api/estudiantes`        | ADMIN  | Crea estudiante            |
| PUT    | `/api/estudiantes/{id}`   | ADMIN  | Actualiza estudiante       |
| DELETE | `/api/estudiantes/{id}`   | ADMIN  | Desactiva estudiante       |
| GET    | `/api/cursos`             | USER   | Lista cursos               |
| GET    | `/api/cursos/{id}`        | USER   | Obtiene curso              |
| POST   | `/api/cursos`             | ADMIN  | Crea curso                 |
| PUT    | `/api/cursos/{id}`        | ADMIN  | Actualiza curso            |
| DELETE | `/api/cursos/{id}`        | ADMIN  | Desactiva curso            |

### Ejemplo con curl

```bash
# Obtener token
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}' | \
  python3 -c "import sys,json; print(json.load(sys.stdin)['token'])")

# Listar estudiantes
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/estudiantes

# Crear nuevo estudiante
curl -X POST http://localhost:8080/api/estudiantes \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Luis","apellido":"Pérez","email":"luis@test.cl"}'
```

---

## Conceptos aplicados por lección

| Lección | Tema                     | Implementación principal                              |
|---------|--------------------------|-------------------------------------------------------|
| 1       | Maven y ciclo de vida     | `pom.xml`, dependencias Spring Boot 3                 |
| 2       | Spring MVC                | `@Controller`, `@GetMapping`, `@PostMapping`, Thymeleaf |
| 3       | Spring Data JPA           | `JpaRepository`, `@Service`, `@Transactional`, H2    |
| 4       | Spring Security           | `SecurityConfig`, roles ADMIN/USER, login/logout      |
| 5       | REST + JWT                | `@RestController`, `JwtUtil`, `JwtAuthFilter`         |

---

## Entregables

- [x] Código fuente completo con estructura Maven
- [x] `README.md` con instrucciones de uso y documentación de API
- [x] Base de datos H2 embebida con datos de ejemplo (`data.sql`)
- [x] Pruebas de integración (`SpringEduManagerApplicationTests.java`)
- [x] API REST documentada con ejemplos curl/Postman
