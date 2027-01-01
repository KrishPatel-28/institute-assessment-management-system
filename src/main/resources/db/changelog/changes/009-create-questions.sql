--liquibase formatted sql
--changeset krish:008-create-questions

CREATE TABLE questions (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    question VARCHAR(255) NOT NULL,
    test_id BIGINT,
    CONSTRAINT fk_questions_test FOREIGN KEY (test_id) REFERENCES tests(id)
);

--rollback DROP TABLE IF EXISTS questions;
