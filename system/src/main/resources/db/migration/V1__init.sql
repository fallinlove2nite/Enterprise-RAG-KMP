CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_user_username (username)
);

CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT NOT NULL AUTO_INCREMENT,
    code VARCHAR(64) NOT NULL,
    name VARCHAR(128) NOT NULL,
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_role_code (code)
);

CREATE TABLE IF NOT EXISTS sys_permission (
    id BIGINT NOT NULL AUTO_INCREMENT,
    code VARCHAR(128) NOT NULL,
    name VARCHAR(256) NOT NULL,
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_sys_permission_code (code)
);

CREATE TABLE IF NOT EXISTS sys_user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_sys_user_role_user FOREIGN KEY (user_id) REFERENCES sys_user(id),
    CONSTRAINT fk_sys_user_role_role FOREIGN KEY (role_id) REFERENCES sys_role(id)
);

CREATE TABLE IF NOT EXISTS sys_role_permission (
    role_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_sys_role_permission_role FOREIGN KEY (role_id) REFERENCES sys_role(id),
    CONSTRAINT fk_sys_role_permission_permission FOREIGN KEY (permission_id) REFERENCES sys_permission(id)
);

CREATE TABLE IF NOT EXISTS km_file (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    bucket VARCHAR(128) NOT NULL,
    object_key VARCHAR(512) NOT NULL,
    filename VARCHAR(256) NOT NULL,
    content_type VARCHAR(128),
    size_bytes BIGINT NOT NULL DEFAULT 0,
    md5 VARCHAR(64),
    status VARCHAR(32) NOT NULL DEFAULT 'UPLOADED',
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    KEY idx_km_file_user_id (user_id)
);

CREATE TABLE IF NOT EXISTS km_file_chunk (
    id BIGINT NOT NULL AUTO_INCREMENT,
    file_id BIGINT NOT NULL,
    chunk_index INT NOT NULL,
    chunk_size INT NOT NULL,
    start_offset BIGINT NOT NULL,
    end_offset BIGINT NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'CREATED',
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_km_file_chunk_file_index (file_id, chunk_index),
    CONSTRAINT fk_km_file_chunk_file FOREIGN KEY (file_id) REFERENCES km_file(id)
);

CREATE TABLE IF NOT EXISTS km_knowledge_base (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(128) NOT NULL,
    description VARCHAR(1024),
    owner_user_id BIGINT NOT NULL,
    visibility VARCHAR(32) NOT NULL DEFAULT 'PRIVATE',
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_km_kb_name_owner (owner_user_id, name)
);

CREATE TABLE IF NOT EXISTS km_document (
    id BIGINT NOT NULL AUTO_INCREMENT,
    knowledge_base_id BIGINT NOT NULL,
    file_id BIGINT NOT NULL,
    title VARCHAR(256) NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'CREATED',
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    KEY idx_km_document_kb_id (knowledge_base_id),
    CONSTRAINT fk_km_document_kb FOREIGN KEY (knowledge_base_id) REFERENCES km_knowledge_base(id),
    CONSTRAINT fk_km_document_file FOREIGN KEY (file_id) REFERENCES km_file(id)
);

CREATE TABLE IF NOT EXISTS km_vector_index (
    id BIGINT NOT NULL AUTO_INCREMENT,
    knowledge_base_id BIGINT NOT NULL,
    document_id BIGINT NOT NULL,
    chunk_id BIGINT NOT NULL,
    embedding_model VARCHAR(128) NOT NULL,
    vector_id VARCHAR(128) NOT NULL,
    meta_json JSON,
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    KEY idx_km_vector_index_kb_id (knowledge_base_id),
    KEY idx_km_vector_index_doc_id (document_id),
    CONSTRAINT fk_km_vector_index_kb FOREIGN KEY (knowledge_base_id) REFERENCES km_knowledge_base(id),
    CONSTRAINT fk_km_vector_index_doc FOREIGN KEY (document_id) REFERENCES km_document(id),
    CONSTRAINT fk_km_vector_index_chunk FOREIGN KEY (chunk_id) REFERENCES km_file_chunk(id)
);

CREATE TABLE IF NOT EXISTS chat_history (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    session_id VARCHAR(128) NOT NULL,
    role VARCHAR(32) NOT NULL,
    content TEXT NOT NULL,
    created_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    KEY idx_chat_history_user_session (user_id, session_id)
);

CREATE TABLE IF NOT EXISTS task (
    id BIGINT NOT NULL AUTO_INCREMENT,
    type VARCHAR(64) NOT NULL,
    status VARCHAR(32) NOT NULL,
    payload_json JSON,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    PRIMARY KEY (id),
    KEY idx_task_status (status)
);
