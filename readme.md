# Sistema de Gestión de Citas Médicas

API REST para la gestión de citas médicas desarrollada con Spring Boot y arquitectura hexagonal.

## Tecnologías

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- MapStruct
- Lombok
- Maven

## Arquitectura

Este proyecto implementa **Arquitectura Hexagonal** (Clean Architecture) con las siguientes capas:

- **Domain**: Lógica de negocio y modelos
- **Application**: Casos de uso y DTOs
- **Infrastructure**: Adaptadores (REST, persistencia)

## Ejecución

### Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/appointments-system.git
cd appointments-system
```

### Compilar
```bash
mvn clean install
```

### Ejecutar
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## Endpoints

| Método | Endpoint                    | Descripción |
|--------|-----------------------------|-------------|
| POST | `/api/appointments/create`  | Crear cita |
| GET | `/api/appointments`         | Listar todas |
| GET | `/api/appointments/{id}`    | Buscar por ID |
| PUT | `/api/appointments/{id}`    | Actualizar |
| DELETE | `/api/appointments/{id}`    | Eliminar |

## Base de Datos H2

Acceder a la consola H2: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:appointmentsdb`
- Username: `sa`
- Password: *(vacío)*

## Ejemplo de Request
```json
{
  "patientName": "Juan Pérez",
  "doctorName": "Dra. María González",
  "appointmentDate": "2025-12-01T10:00:00",
  "appointmentStatus": "SCHEDULED"
}
```

## Autor
Desarrollado como práctica para prueba técnica