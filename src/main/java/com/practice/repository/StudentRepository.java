package com.practice.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Students;

public interface StudentRepository extends JpaRepository<Students, Long> {
    Optional<Students> findByUuid(UUID uuid);
}
