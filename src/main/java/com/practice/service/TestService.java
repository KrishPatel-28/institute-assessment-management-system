package com.practice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;

import com.practice.dto.TestRequestDTO;
import com.practice.dto.TestResponseDTO;
import com.practice.dto.TestSummaryDTO;
import com.practice.entity.Tests;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;

public interface TestService {
	TestResponseDTO createTest(TestRequestDTO request) throws NotFoundException, ConflictException;

	TestResponseDTO updateTest(TestRequestDTO request) throws NotFoundException, ConflictException;

	Tests getTestEntity(UUID uuid) throws NotFoundException;

	TestResponseDTO getTest(UUID uuid) throws NotFoundException;

	Page<TestSummaryDTO> getAllTest(int pageNo, int pageSize, String sortBy, String sortDir);

	void deleteTest(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);

	void validateTest(String name, UUID courseUuid) throws ConflictException;
}
