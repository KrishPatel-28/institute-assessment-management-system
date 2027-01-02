package com.practice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;

import com.practice.dto.InstituteRequestDTO;
import com.practice.dto.InstituteResponseDTO;
import com.practice.entity.Institutes;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;

public interface InstituteService {
	InstituteResponseDTO createInstitute(Long id, InstituteRequestDTO request) throws ConflictException;

	InstituteResponseDTO updateInstitute(InstituteRequestDTO request) throws NotFoundException, ConflictException;

	Institutes getInstituteEntity(UUID uuid) throws NotFoundException;

	InstituteResponseDTO getInstitute(UUID uuid) throws NotFoundException;

	Page<InstituteResponseDTO> getAllInstitute(int pageNo, int pageSize, String sortBy, String sortDir);

	void deleteInstitute(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);

	void validateInstitute(String name) throws ConflictException;
}
