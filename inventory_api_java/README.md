# API REST de Inventario

API simple con Java Spring Boot para gestionar un inventario de productos.

## Endpoints
- GET /products -> lista todos los productos
- POST /products -> añade un producto
- PUT /products/{id} -> actualiza un producto
- DELETE /products/{id} -> elimina un producto

## Tecnologías
- Java 17
- Spring Boot
- H2 Database

## Ejecución
```bash
./mvnw spring-boot:run
```