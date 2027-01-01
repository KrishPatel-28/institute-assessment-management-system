--liquibase formatted sql
--changeset krish:007-create-courses

CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    name VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    institute_id BIGINT,
    teacher_id BIGINT,
    CONSTRAINT fk_courses_institute FOREIGN KEY (institute_id) REFERENCES institutes(id),
    CONSTRAINT fk_teachers FOREIGN KEY (teacher_id) REFERENCES teachers(id)
    
);

--rollback DROP TABLE IF EXISTS courses;
