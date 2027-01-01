--liquibase formatted sql
--changeset krish:001-create-institutes

CREATE TABLE institutes (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    name VARCHAR(150) NOT NULL,
    address VARCHAR(250) NOT NULL
);

--rollback DROP TABLE IF EXISTS institutes;