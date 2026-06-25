# QUANTA BOM Service

Microservicio reactivo para el módulo **Bill of Materials (BOM)** del sistema MRP de QUANTA. Gestiona productos, sus listas de materiales y calcula insumos requeridos para órdenes de producción. Expone operarios consumiendo una API externa de forma 100 % reactiva.

## Stack

| Tecnología | Uso |
|---|---|
| Java 21 | Records, sealed classes, var |
| Spring Boot 3.4 | WebFlux |
| R2DBC + H2 | Persistencia reactiva (sin JPA) |
| WebClient | Consumo de API externa |
| Maven | Build |
| JUnit 5 + StepVerifier | Tests reactivos |

## Arquitectura

Arquitectura **Hexagonal (Ports & Adapters)**:

```
com.quanta.bom
├── domain/              # Modelo, puertos, excepciones, lógica pura
│   ├── model/
│   ├── port/in/         # Casos de uso (driving ports)
│   ├── port/out/        # Repositorios y gateways (driven ports)
│   ├── service/         # Servicios de dominio sin frameworks
│   └── exception/
├── application/         # Implementación de casos de uso
│   └── service/
└── infrastructure/      # Adaptadores REST, R2DBC, WebClient
    ├── adapter/in/web/
    ├── adapter/out/
    └── config/
```

El dominio no depende de Spring ni de infraestructura.

## Requisitos previos

- Java 21+
- Maven 3.9+

El proyecto incluye `.mvn/settings.xml` y `.mvn/maven.config` para resolver dependencias desde **Maven Central** (`https://repo.maven.apache.org/maven2`), sin depender de repositorios corporativos externos.

## Compilar y ejecutar

```bash
mvn clean package
mvn spring-boot:run
```

La aplicación arranca en `http://localhost:8080`.

## Endpoints

| Método | URL | Descripción | HTTP |
|---|---|---|---|
| POST | `/products` | Crear producto | 201 |
| POST | `/products/{productId}/materials` | Agregar material al BOM | 201 |
| GET | `/production/calculate?productId=&quantity=` | Calcular materiales | 200 |
| GET | `/operators` | Listar operarios (API externa) | 200 |

### Ejemplo completo — Zapato x 100

```bash
# 1. Crear producto
curl -s -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Zapato"}'

# 2. Agregar materiales (asumiendo productId=1)
curl -s -X POST http://localhost:8080/products/1/materials \
  -H "Content-Type: application/json" \
  -d '{"material":"Cuero","quantity":2}'

curl -s -X POST http://localhost:8080/products/1/materials \
  -H "Content-Type: application/json" \
  -d '{"material":"Suela","quantity":1}'

curl -s -X POST http://localhost:8080/products/1/materials \
  -H "Content-Type: application/json" \
  -d '{"material":"Cordones","quantity":1}'

# 3. Calcular producción
curl -s "http://localhost:8080/production/calculate?productId=1&quantity=100"

# 4. Consultar operarios
curl -s http://localhost:8080/operators
```

Respuesta esperada del cálculo:

```json
{
  "product": "Zapato",
  "quantity": 100,
  "materials": [
    { "material": "Cuero", "required": 200 },
    { "material": "Suela", "required": 100 },
    { "material": "Cordones", "required": 100 }
  ]
}
```

## Tests

```bash
mvn test
```

Incluye tests con **StepVerifier** para el servicio de producción y el controller de operarios.

## Postman

Importa la colección desde:

```
postman/QUANTA-BOM-Service.postman_collection.json
postman/QUANTA-BOM-Local.postman_environment.json
```

Flujo sugerido en Postman (carpeta **Products & BOM** → **Production** → **Operators**):

1. **Crear Producto** — guarda automáticamente el `productId` en variables de colección
2. **Agregar Material** (Cuero, Suela, Cordones)
3. **Calcular Materiales (100 zapatos)**
4. **Listar Operarios**

## Decisiones de diseño

1. **Separación dominio/infraestructura**: entidades R2DBC (`ProductEntity`, `BomItemEntity`) viven solo en infraestructura; el dominio usa records inmutables.
2. **Pipeline reactivo end-to-end**: controllers, servicios y repositorios retornan `Mono`/`Flux` sin bloqueos.
3. **WebClient como bean**: configurado con timeout de conexión y respuesta; URL externalizada en `application.yml`.
4. **Cálculo de producción en dominio**: `ProductionCalculationService` es puro Java, fácil de testear sin Reactor.
5. **Manejo de errores**: `@RestControllerAdvice` reactivo con códigos HTTP semánticos (404 producto, 502 API externa, 400 validación).

## Configuración

```yaml
external:
  jsonplaceholder:
    base-url: https://jsonplaceholder.typicode.com
    timeout: 5s
```
