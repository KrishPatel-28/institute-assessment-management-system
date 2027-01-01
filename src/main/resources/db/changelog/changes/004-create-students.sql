--liquibase formatted sql
--changeset krish:004-create-students

CREATE TABLE students (
	id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    name VARCHAR(200),
    user_id BIGINT,
    CONSTRAINT fk_users FOREIGN KEY (user_id) REFERENCES users(id)
);

--rollback DROP TABLE IF EXISTS students;