# Phase 0 Database Design

## Scope

This document defines the initial ER model for:

- User/authentication/RBAC (system service)
- File metadata + chunk metadata (file/parser services)
- Knowledge base + document metadata (knowledge domain)
- Vector index metadata (RAG domain)
- Chat history (chat domain)
- Task table (async workflow / background jobs)

## ER Diagram (Mermaid)

```mermaid
erDiagram
  SYS_USER {
    BIGINT id PK
    VARCHAR username UK
    VARCHAR password_hash
    TINYINT status
    DATETIME created_at
    DATETIME updated_at
  }

  SYS_ROLE {
    BIGINT id PK
    VARCHAR code UK
    VARCHAR name
    DATETIME created_at
  }

  SYS_PERMISSION {
    BIGINT id PK
    VARCHAR code UK
    VARCHAR name
    DATETIME created_at
  }

  SYS_USER_ROLE {
    BIGINT user_id PK
    BIGINT role_id PK
  }

  SYS_ROLE_PERMISSION {
    BIGINT role_id PK
    BIGINT permission_id PK
  }

  KM_FILE {
    BIGINT id PK
    BIGINT user_id
    VARCHAR bucket
    VARCHAR object_key
    VARCHAR filename
    VARCHAR content_type
    BIGINT size_bytes
    VARCHAR md5
    VARCHAR status
    DATETIME created_at
  }

  KM_FILE_CHUNK {
    BIGINT id PK
    BIGINT file_id FK
    INT chunk_index
    INT chunk_size
    BIGINT start_offset
    BIGINT end_offset
    VARCHAR status
    DATETIME created_at
  }

  KM_KNOWLEDGE_BASE {
    BIGINT id PK
    VARCHAR name
    VARCHAR description
    BIGINT owner_user_id
    VARCHAR visibility
    DATETIME created_at
  }

  KM_DOCUMENT {
    BIGINT id PK
    BIGINT knowledge_base_id FK
    BIGINT file_id FK
    VARCHAR title
    VARCHAR status
    DATETIME created_at
  }

  KM_VECTOR_INDEX {
    BIGINT id PK
    BIGINT knowledge_base_id FK
    BIGINT document_id FK
    BIGINT chunk_id FK
    VARCHAR embedding_model
    VARCHAR vector_id
    JSON meta_json
    DATETIME created_at
  }

  CHAT_HISTORY {
    BIGINT id PK
    BIGINT user_id
    VARCHAR session_id
    VARCHAR role
    TEXT content
    DATETIME created_at
  }

  TASK {
    BIGINT id PK
    VARCHAR type
    VARCHAR status
    JSON payload_json
    DATETIME created_at
    DATETIME updated_at
  }

  SYS_USER ||--o{ SYS_USER_ROLE : has
  SYS_ROLE ||--o{ SYS_USER_ROLE : assigned

  SYS_ROLE ||--o{ SYS_ROLE_PERMISSION : grants
  SYS_PERMISSION ||--o{ SYS_ROLE_PERMISSION : includes

  SYS_USER ||--o{ KM_FILE : uploads
  KM_FILE ||--o{ KM_FILE_CHUNK : split_into

  SYS_USER ||--o{ KM_KNOWLEDGE_BASE : owns
  KM_KNOWLEDGE_BASE ||--o{ KM_DOCUMENT : contains
  KM_FILE ||--o{ KM_DOCUMENT : source_of

  KM_KNOWLEDGE_BASE ||--o{ KM_VECTOR_INDEX : indexes
  KM_DOCUMENT ||--o{ KM_VECTOR_INDEX : has_vectors
  KM_FILE_CHUNK ||--o{ KM_VECTOR_INDEX : referenced_by

  SYS_USER ||--o{ CHAT_HISTORY : chats
  SYS_USER ||--o{ TASK : triggers
```

## Notes & Conventions

- All timestamps are stored in `DATETIME` (MySQL) and mapped to `LocalDateTime` in Java.
- `*_json` fields are stored as `JSON` (MySQL 8). In unit tests (H2), JSON is mapped to `CLOB`.
- This schema is created by Flyway in `system` service for Phase 0 bootstrap. In later phases, tables will be owned by their respective services with migration boundaries.

