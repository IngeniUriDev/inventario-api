# 📦 API REST de Gestión de Inventario

API RESTful robusta y escalable para la gestión de productos, categorías y control de stock. Desarrollada aplicando arquitectura en capas, principios SOLID y Clean Architecture.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-red)

##  Descripción
Este proyecto simula un sistema backend real para el control de inventarios. Permite crear, leer, actualizar y eliminar categorías y productos, validando reglas de negocio (como stock no negativo y precios mayores a cero) y manejando errores de forma global y profesional.

## Tecnologías Utilizadas
* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.2 (Web, Data JPA, Validation)
* **Base de Datos:** PostgreSQL 16
* **ORM:** Hibernate / Spring Data JPA
* **Documentación:** SpringDoc OpenAPI (Swagger)
* **Herramientas:** Maven, Lombok, Git

## Características Principales
**Arquitectura en Capas:** Separación clara entre Controladores, Servicios, Repositorios y Entidades.
**DTOs (Data Transfer Objects):** Seguridad y eficiencia en el transporte de datos.
**Validaciones Automáticas:** Uso de `@Valid` y anotaciones de Jakarta Validation.
**Manejo Global de Excepciones:** Respuestas JSON limpias y estandarizadas para errores (400, 404, 500).
**Documentación Interactiva:** API documentada automáticamente con Swagger UI.

## Cómo ejecutar el proyecto

### Prerrequisitos
* Java 17 o superior
* Maven 3.8+
* PostgreSQL 16 instalado y corriendo en el puerto 5432

### Pasos de instalación
1. Clona el repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/inventario-api.git