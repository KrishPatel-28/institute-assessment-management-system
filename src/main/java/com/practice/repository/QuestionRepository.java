package com.practice.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Questions;

public interface QuestionRepository extends JpaRepository<Questions, Long> {

	@EntityGraph(attributePaths = { "test", "test.course", "test.course.teacher", "test.course.teacher.user",
			"test.course.students" })
	Optional<Questions> findByUuidAndIsActiveTrue(UUID uuid);

	Page<Questions> findAllByIsActiveTrue(Pageable pageable);

	boolean existsByUuidAndIsActiveTrue(UUID uuid);

	Page<Questions> findAllByIsActiveTrueAndTestUuid(UUID testUuid, Pageable pageable);

	boolean existsByQuestionIgnoreCaseAndTest_UuidAndIsActiveTrue(String name, UUID testUuid);
}
