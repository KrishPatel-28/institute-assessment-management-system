package com.practice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Admins;

public interface AdminRepository extends JpaRepository<Admins, Long> {
    Optional<Admins> findByUser_Id(Long userId);
}
