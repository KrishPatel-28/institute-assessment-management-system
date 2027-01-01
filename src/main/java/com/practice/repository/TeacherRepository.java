package com.practice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Teachers;

public interface TeacherRepository extends JpaRepository<Teachers, Long> {
    Optional<Teachers> findByUser_id(Long id);
}
