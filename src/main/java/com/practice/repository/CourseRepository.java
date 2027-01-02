package com.practice.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.practice.entity.Courses;

public interface CourseRepository extends JpaRepository<Courses, Long>, JpaSpecificationExecutor<Courses> {

	@EntityGraph(attributePaths = { "teacher", "teacher.user", "students", "students.user" })
	Optional<Courses> findByUuidAndIsActiveTrue(UUID uuid);

	Page<Courses> findAllByIsActiveTrue(Specification<Courses> search, Pageable pageable);

	boolean existsByUuidAndIsActiveTrue(UUID uuid);

	boolean existsByNameIgnoreCaseAndInstitute_UuidAndIsActiveTrue(String name, UUID instituteUuid);
}
