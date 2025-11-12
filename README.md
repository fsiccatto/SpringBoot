# Gestión de Productos

<p align="center"><img src="./logo.svg" alt="Logo" width="180" /></p>

Este es la API REST sencilla para gestionar productos (nombre, descripción, precio, stock y categoría). Está hecha con Spring Boot y usa H2 en memoria para pruebas rápidas. Expone CRUD básico y actualización de stock. Incluí Swagger UI para probar los endpoints desde el navegador.

## Tecnologías
Java 21 · Spring Boot · Spring Web · Spring Data JPA · Hibernate · Validation · H2 · springdoc-openapi

## Ejecutar
```cmd
./gradlew.bat bootRun
```
API: http://localhost:9000  
Swagger: http://localhost:9000/swagger-ui/index.html  
H2: http://localhost:9000/h2-console (JDBC: jdbc:h2:mem:productosdb, usuario: sa)

## Endpoints
GET /api/productos  |  GET /api/productos/{id}  |  GET /api/productos/categoria/{categoria}  
POST /api/productos  |  PUT /api/productos/{id}  |  PATCH /api/productos/{id}/stock  |  DELETE /api/productos/{id}

