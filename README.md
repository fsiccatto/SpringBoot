# Gestión de Productos (Spring Boot)

Aplicación REST para gestionar productos con categorías, stock y precios. Incluye documentación OpenAPI (Swagger UI) y base de datos en memoria H2.

## Tecnologías
- Java 21
- Spring Boot 3.5.7
- Spring Data JPA / Hibernate
- H2 (memoria)
- springdoc-openapi (Swagger UI)

## Requisitos
- JDK 21 instalado
- Git (para versionado)
- (Opcional) GitHub CLI (`gh`) autenticado para crear y subir el repo automáticamente

## Ejecutar el proyecto

En Windows (CMD o PowerShell):

```
./gradlew.bat build
./gradlew.bat bootRun
```

La aplicación arrancará en: http://localhost:9000

Consola H2: http://localhost:9000/h2-console  
JDBC URL: `jdbc:h2:mem:productosdb`  
Usuario: `sa`  
Password: (vacío)

Swagger UI: http://localhost:9000/swagger-ui/index.html

## Endpoints principales
- GET /api/productos
- GET /api/productos/{id}
- GET /api/productos/categoria/{categoria}
- POST /api/productos
- PUT /api/productos/{id}
- PATCH /api/productos/{id}/stock
- DELETE /api/productos/{id}

## Ejemplo creación de producto (POST)
```
POST /api/productos
Content-Type: application/json
{
  "nombre": "Laptop",
  "descripcion": "Ultrabook 16GB RAM",
  "precio": 1299.99,
  "stock": 10,
  "categoria": "ELECTRONICA"
}
```

## Inicializar repositorio Git (si aún no lo está)
```
git init
git add .
git commit -m "Inicial: proyecto gestion productos"
```

## Subir a GitHub con CLI (recomendado)
Si tienes `gh` instalado y logueado (`gh auth login`):
```
git branch -M main
gh repo create SpringBoot --public --source . --remote origin --push
```

## Subir a GitHub manualmente (sin `gh`)
1. Crea un repositorio vacío llamado `SpringBoot` en GitHub.
2. Conecta el remoto y empuja:
```
git branch -M main
git remote add origin https://github.com/fsiccatto/SpringBoot.git
git push -u origin main
```

## Notas
- La BD se reinicia en cada arranque (memoria). Para persistencia real usar un motor como PostgreSQL.
- Cambiar `spring.jpa.hibernate.ddl-auto` a `update` si se desea mantener datos (en BD persistente).

## Licencia
Uso académico.
