package com.practice.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Tests;

public interface TestRepository extends JpaRepository<Tests, Long> {

	@EntityGraph(attributePaths = { "course", "course.teacher", "course.teacher.user", "course.students" })
	Optional<Tests> findByUuidAndIsActiveTrue(UUID uuid);

	Page<Tests> findAllByIsActiveTrue(Pageable pageable);

	boolean existsByUuidAndIsActiveTrue(UUID uuid);

	boolean existsByNameIgnoreCaseAndCourse_UuidAndIsActiveTrue(String name, UUID courseUuid);
}
