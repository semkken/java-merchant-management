# Merchant Management for tutorial by Kasemsan

A clean-architecture style **Spring Boot** multi-module project for merchant onboarding and management.  
It uses **PostgreSQL**, **Flyway**, **Spring Data JPA**, **springdoc-openapi**, **Lombok**, and **Spring Security**.

## Project Structure
```
merchant-management/
├── domain/          # Domain entities & exceptions
├── application/     # Use cases, DTOs, application-level exceptions
├── infrastructure/  # Adapters: JPA repositories, REST controllers, Flyway, OpenAPI dep
├── delivery/        # Boot module: Spring Boot app & configs (Security, Swagger, Interceptor)
├── merchantdb.sql   # Postgres bootstrap not upload
├── Dockerfile
├── docker-compose.yml
└── README.md
```

## Quick Start (Docker)
```bash
docker compose up --build
# App: http://localhost:8080
# Swagger: http://localhost:8080/swagger-ui.html
```

## Quick Start (Local)
1. Ensure PostgreSQL is running and has `merchantdb` (user/pass `merchant`), or run `merchantdb.sql`.
2. Configure `delivery/src/main/resources/application.properties` for JDBC URL & creds.
3. Build & Run:
```bash
mvn clean package -DskipTests
cd delivery
mvn spring-boot:run
```

## API
- `POST /api/merchants` – create merchant
- `GET  /api/merchants/{id}` – fetch merchant

OpenAPI UI: `/swagger-ui.html`

## Security
`SecurityConfig` currently permits all endpoints (stateless, CORS on).  
Switch `.anyRequest().permitAll()` → `.authenticated()` and add a JWT filter when you add auth.

## Response Envelope
`ResponseInterceptor` wraps successful JSON responses:
```json
{
  "success": true,
  "data": { ... },
  "timestamp": 1690000000000,
  "path": "/api/...",
  "traceId": "uuid"
}
```
Errors are handled by `GlobalExceptionHandler` and not double-wrapped.
