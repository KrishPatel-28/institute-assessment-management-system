--liquibase formatted sql
--changeset krish:010-create-courses_students

CREATE TABLE courses_students (
    course_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,

    CONSTRAINT pk_courses_students
        PRIMARY KEY (course_id, student_id),

    CONSTRAINT fk_courses_students_course
        FOREIGN KEY (course_id)
        REFERENCES courses(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_courses_students_student
        FOREIGN KEY (student_id)
        REFERENCES students(id)
        ON DELETE CASCADE
);

--rollback DROP TABLE IF EXISTS courses_students;