package com.practice.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Institutes;

public interface InstituteRepository extends JpaRepository<Institutes, Long> {
	@EntityGraph(attributePaths = { "admin", "admin.user" })
	Optional<Institutes> findByUuidAndIsActiveTrue(UUID uuid);

	Page<Institutes> findAllByIsActiveTrue(Pageable pageable);

	boolean existsByUuidAndIsActiveTrue(UUID uuid);

	Boolean existsByNameIgnoreCaseAndIsActiveTrue(String name);

}
