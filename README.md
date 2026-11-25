# Notes API – Sistema de Gestión de Notas

API REST desarrollada con **Java 21 y Spring Boot** para gestionar notas personales, categorías y etiquetas. El proyecto utiliza una arquitectura por capas, buenas prácticas de programación y MySQL como sistema de gestión de base de datos.

## Tecnologías

- **Java 21:** lenguaje de programación.
- **Spring Boot 3:** framework principal.
- **Spring Web:** desarrollo de servicios REST.
- **Spring Data JPA / Hibernate:** persistencia de datos.
- **MySQL 8:** base de datos relacional.
- **Maven:** gestión de dependencias.
- **Lombok:** reducción de código repetitivo.
- **Validation:** validación de datos.
- **Swagger / OpenAPI:** documentación de la API.
- **Postman:** pruebas de endpoints.
- **JUnit 5 / Mockito:** pruebas automatizadas.
- **Flyway:** control de versiones de la base de datos.
- **Spring Security / JWT:** autenticación y autorización.

## Funcionalidades

- Crear, consultar, actualizar y eliminar notas.
- Buscar notas por título.
- Marcar notas como favoritas.
- Archivar y desarchivar notas.
- Crear, consultar, actualizar y eliminar categorías.
- Crear y gestionar etiquetas.
- Asociar múltiples etiquetas a una nota.
- Validar los datos recibidos.
- Documentar los endpoints con Swagger.
- Proteger los endpoints mediante autenticación JWT.

## Arquitectura

El proyecto utiliza una arquitectura por capas:

```text
Controller → Service → Repository → MySQL
```

- **Controller:** recibe y responde a las solicitudes HTTP.
- **Service:** contiene la lógica de negocio.
- **Repository:** gestiona las operaciones con la base de datos.
- **Entity:** representa las tablas de la base de datos.
- **DTO:** define los datos de entrada y salida de la API.
- **Exception:** gestiona los errores de la aplicación.

## Base de datos

Se utilizará MySQL con un modelo relacional compuesto por las siguientes tablas:

- `users`
- `notes`
- `categories`
- `tags`
- `notes_tags`

Se implementarán relaciones uno a muchos y muchos a muchos.

## Documentación y pruebas

- **Swagger UI:** exploración y documentación interactiva de los endpoints.
- **Postman:** pruebas de solicitudes y respuestas HTTP.
- **JUnit 5 y Mockito:** pruebas unitarias y de integración.

## Objetivos del proyecto

- Aplicar los principios de desarrollo de API REST.
- Implementar arquitectura por capas.
- Diseñar y gestionar bases de datos relacionales.
- Aplicar buenas prácticas de programación.
- Implementar autenticación y autorización.
- Desarrollar pruebas automatizadas.
- Gestionar el código mediante Git y GitHub.

## Estado del proyecto

🚧 **En desarrollo**

Las funcionalidades se implementarán progresivamente, aplicando buenas prácticas y documentando cada etapa del desarrollo.