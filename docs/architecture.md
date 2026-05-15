# Phase 0 Architecture (Enterprise RAG Knowledge Platform)

## Goals

- Provide a production-grade, microservice-oriented foundation for an enterprise knowledge management + RAG platform.
- Standardize cross-cutting concerns (API response, exception handling, logging, idempotency, security).
- Enable one-command infrastructure startup through Docker Compose.

## Service Topology

| Module | Type | Responsibility |
|---|---|---|
| gateway | Spring Cloud Gateway (WebFlux) | API entrypoint, routing, CORS, rate limiting, unified policies |
| system | Spring Boot (WebMVC) | User, authentication, RBAC authorization, JWT issuance/validation |
| file | Spring Boot (WebMVC) | File upload, MinIO object management, file metadata management |
| parser | Spring Boot (WebMVC) | Document parsing (PDF/DOCX/HTML/MD), chunking, normalization |
| rag | Spring Boot (WebMVC) | Retrieval, embedding, vector index management, RAG orchestration |
| chat | Spring Boot (WebMVC + WebSocket) | Real-time conversation, session management, streaming responses |
| common | Jar library | Shared primitives: response, exceptions, security, idempotency, tracing, constants |

## Layered Architecture (Per Service)

```mermaid
flowchart TB
  subgraph Client
    U[Browser / App / Service]
  end

  subgraph Gateway[rag-gateway]
    GW[Gateway Filters\nCORS / Rate Limit / Routing]
  end

  subgraph Service[Downstream Services]
    SYS[rag-system\nAuth/RBAC]
    FILE[rag-file\nFile API]
    PARSER[rag-parser\nParse/Chunk]
    RAG[rag-rag\nRetrieve/Embed/Index]
    CHAT[rag-chat\nWebSocket/Chat]
  end

  subgraph Infra[Infrastructure]
    MYSQL[(MySQL 8.0)]
    REDIS[(Redis 7.2)]
    MINIO[(MinIO)]
    ES[(Elasticsearch 8.13 + IK)]
    MQ[(RabbitMQ 3.13)]
    LLM[DeepSeek API\nEmbedding v3 / Chat v3]
  end

  U --> GW --> SYS
  GW --> FILE
  GW --> PARSER
  GW --> RAG
  GW --> CHAT

  SYS --> MYSQL
  SYS --> REDIS
  FILE --> MINIO
  FILE --> MYSQL
  PARSER --> MQ
  PARSER --> MYSQL
  RAG --> ES
  RAG --> MYSQL
  RAG --> LLM
  CHAT --> MYSQL
  CHAT --> REDIS
```

## Core Data Flow (RAG Pipeline)

```mermaid
sequenceDiagram
  autonumber
  participant C as Client
  participant G as Gateway
  participant F as File Service
  participant P as Parser Service
  participant R as RAG Service
  participant L as DeepSeek API
  participant E as Elasticsearch

  C->>G: Upload file / create KB / ask question
  G->>F: Store object to MinIO + save metadata
  F-->>G: fileId
  G->>P: Parse/Chunk request (async via MQ in later phases)
  P-->>G: chunk list / status
  G->>R: Embed chunks
  R->>L: Embedding V3
  L-->>R: vectors
  R->>E: Index vectors + keywords (IK)
  E-->>R: indexed
  G-->>C: Ready for search/chat
```

## Cross-Cutting Concerns (Phase 0)

- **Unified response**: `ApiResponse<T>` for consistent client-side handling.
- **Global exceptions**: `GlobalExceptionHandler` maps exceptions to business codes.
- **Tracing**: `TraceIdFilter` injects `X-Trace-Id` and logs it via MDC.
- **Idempotency**: `@Idempotent` + Redis guard (enabled by default).
- **Security**: JWT-based stateless authentication + RBAC model (system service).
- **Rate limiting**: Gateway Redis-based `RequestRateLimiter` with IP key resolver.

