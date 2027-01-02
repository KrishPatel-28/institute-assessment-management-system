package com.practice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;

import com.practice.dto.CourseRequestDTO;
import com.practice.dto.CourseResponseDTO;
import com.practice.dto.CourseSummaryDTO;
import com.practice.entity.Courses;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;

public interface CourseService {
	CourseResponseDTO createCourse(Long id, CourseRequestDTO request) throws NotFoundException, ConflictException;

	CourseResponseDTO updateCourse(CourseRequestDTO request) throws NotFoundException, ConflictException;

	Courses getCourseEntity(UUID uuid) throws NotFoundException;

	CourseResponseDTO getCourse(UUID uuid) throws NotFoundException;

	Page<CourseSummaryDTO> getAllCourse(String description, String search, int pageNo, int pageSize, String sortBy,
			String sortDir);

	void deleteCourse(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);

	boolean enrollStudent(UUID courseUuid, UUID studentUuid) throws NotFoundException;

	void validateCourse(String name, UUID instituteUuid) throws ConflictException;
}
