# Enterprise RAG Intelligent Knowledge Management Platform

Production-grade enterprise knowledge management platform with a microservice-oriented architecture and an initial RAG (Retrieval-Augmented Generation) foundation.

## Tech Stack (Phase 0)

- Java 17, Spring Boot 3.2.5
- Spring Cloud Gateway (API gateway)
- Spring Security 6 + JWT (RBAC-ready)
- MyBatis-Plus 3.5.5 (+ code generator)
- MySQL 8.0, Redis 7.2
- MinIO (S3 compatible object storage)
- Elasticsearch 8.13 (+ IK analyzer)
- RabbitMQ 3.13 (+ delayed message exchange plugin)
- OpenAPI/Swagger (springdoc)

## Repository Layout

- `common`: shared primitives (API response, exception handling, JWT utilities, idempotency, tracing)
- `gateway`: Spring Cloud Gateway (routing + CORS + Redis rate limiting)
- `system`: Auth/RBAC service (register/login, JWT issuance/validation)
- `file` / `parser` / `rag` / `chat`: service skeletons for later phases
- `docs`: architecture + database design
- `docker`: Dockerfiles for infrastructure customization and service images

## Prerequisites

- Java 17 installed
- Maven installed
- Docker + Docker Compose installed

On macOS, if Maven reports `JAVA_HOME is not defined correctly`, run commands as:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn test
```

## Quick Start (Docker Compose)

1. Configure environment variables:

- Update `.env` if needed (e.g. MySQL password, JWT secret).

2. Start everything:

```bash
docker compose up -d
```

3. Verify services:

- Gateway: `http://localhost:18080/actuator/health`
- System: `http://localhost:18081/actuator/health`
- RabbitMQ Management UI: `http://localhost:15672` (default: `admin/admin`)
- MinIO Console: `http://localhost:9001` (default: `minioadmin/minioadmin`)
- Elasticsearch: `http://localhost:9200`

## Ports

| Component | Port |
|---|---|
| rag-gateway | 18080 |
| rag-system | 18081 |
| MySQL | 3306 |
| Redis | 6379 |
| MinIO API / Console | 9000 / 9001 |
| Elasticsearch | 9200 |
| RabbitMQ AMQP / Management | 5672 / 15672 |

## API Usage

All examples below go through the gateway (`http://localhost:18080`).

### Register

```bash
curl -X POST 'http://localhost:18080/api/system/auth/register' \
  -H 'Content-Type: application/json' \
  -H 'Idempotency-Key: 11111111-1111-1111-1111-111111111111' \
  -d '{"username":"alice","password":"password123"}'
```

### Login

```bash
curl -X POST 'http://localhost:18080/api/system/auth/login' \
  -H 'Content-Type: application/json' \
  -d '{"username":"alice","password":"password123"}'
```

The response contains `accessToken` and `refreshToken`.

### Current User Profile

```bash
ACCESS_TOKEN="REPLACE_WITH_ACCESS_TOKEN"
curl 'http://localhost:18080/api/system/users/me' \
  -H "Authorization: Bearer ${ACCESS_TOKEN}"
```

## OpenAPI / Swagger UI

- System service: `http://localhost:18081/swagger-ui.html`

Note: In Phase 0, Swagger UI is exposed per-service (not aggregated in the gateway).

## Running Locally (Without Docker)

Start infrastructure first:

```bash
docker compose up -d mysql redis
```

Then run services:

```bash
mvn -pl system -am spring-boot:run
mvn -pl gateway -am spring-boot:run
```

## Tests

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn test
```

`system` module includes a full auth flow test (`register -> login -> /me`) based on H2 in-memory database.

## MyBatis-Plus Code Generator

The generator is provided as a test entrypoint:

```bash
export MYSQL_HOST=localhost
export MYSQL_PORT=3306
export MYSQL_DB=rag_platform
export MYSQL_USER=root
export MYSQL_PASSWORD=root

mvn -pl system -Dtest=MybatisPlusCodeGenerator test
```

Generated files will be written to:

- Java: `system/src/main/java`
- Mapper XML: `system/src/main/resources/mapper`

## Documentation

- Architecture: [architecture.md](docs/architecture.md)
- Database design: [database.md](docs/database.md)

## Security Notes

- Do not use the default JWT secret in production.
- Always inject `RAG_JWT_SECRET_BASE64` through your secret management system.

