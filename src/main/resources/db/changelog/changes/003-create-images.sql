--liquibase formatted sql
--changeset krish:003-create-images

CREATE TABLE images (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL UNIQUE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    original_name VARCHAR(255) NOT NULL,
    stored_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(255) NOT NULL,
    institute_id BIGINT NOT NULL,
    CONSTRAINT fk_images_institute FOREIGN KEY (institute_id) REFERENCES institutes(id)
);

--rollback DROP TABLE IF EXISTS images;
