--liquibase formatted sql
--changeset krish:004-create-tests

CREATE TABLE tests (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    name VARCHAR(150) NOT NULL,
    course_id BIGINT,
    CONSTRAINT fk_tests_course FOREIGN KEY (course_id) REFERENCES courses(id)
);

--rollback DROP TABLE IF EXISTS tests;
