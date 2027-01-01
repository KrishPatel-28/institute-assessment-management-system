package com.practice.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Images;

public interface ImagesRepository extends JpaRepository<Images, Long> {
    Page<Images> findAllByIsActiveTrueAndInstitute_Uuid(UUID uuid, Pageable pageable);
}
