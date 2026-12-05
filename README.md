# FERROSTOCK

Sistema web de ventas e inventario para una ferretería.

## Descripción
FERROSTOCK es una aplicación desarrollada para apoyar la administración de una ferretería mediante el registro y control de productos, categorías e inventario.

## Tecnologías utilizadas
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Thymeleaf
- HTML y CSS
- Maven

## Arquitectura
El proyecto utiliza el patrón Modelo-Vista-Controlador (MVC).

## Funcionalidades implementadas
- Visualización del sistema.
- Registro y consulta de productos.
- Registro y consulta de categorías.
- Conexión con base de datos MySQL.
- Persistencia de la información.

## Requisitos
- Java JDK.
- MySQL Server.
- Maven.

## Configuración
Configurar la conexión a MySQL en `application.properties` y definir la variable de entorno `DB_PASSWORD` con la contraseña de la base de datos.

## Ejecución
Desde la carpeta del proyecto ejecutar:

`mvnw.cmd spring-boot:run`

Después ingresar desde el navegador a:

`http://localhost:8080`

## Estado del proyecto
Proyecto académico en desarrollo como parte del programa Tecnólogo en Análisis y Desarrollo de Software del SENA.
