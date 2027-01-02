package com.practice.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.practice.dto.InstituteRequestDTO;
import com.practice.dto.InstituteResponseDTO;
import com.practice.entity.Admins;
import com.practice.entity.Institutes;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.mapper.InstituteMapper;
import com.practice.repository.AdminRepository;
import com.practice.repository.InstituteRepository;
import com.practice.service.InstituteService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Throwable.class)
@Slf4j
public class InstituteServiceImpl implements InstituteService {
	private final InstituteRepository instituteRepository;
	private final AdminRepository adminRepository;
	private final InstituteMapper instituteMapper;

	@Override
	public InstituteResponseDTO createInstitute(Long id, InstituteRequestDTO request) throws ConflictException {

		Admins admin = adminRepository.findByUser_Id(id)
				.orElseThrow(() -> new UsernameNotFoundException("No user found with id " + id));

		request.setName(request.getName().trim());
		validateInstitute(request.getName());

		Institutes institute = instituteMapper.toEntity(request);
		institute.setAdmin(admin);

		Institutes savedInstitute = instituteRepository.save(institute);
		log.info("Institute created with uuid={}", savedInstitute.getUuid());

		return instituteMapper.toResponse(savedInstitute);
	}

	@Override
	public InstituteResponseDTO updateInstitute(InstituteRequestDTO request)
			throws NotFoundException, ConflictException {

		request.setName(request.getName().trim());

		validateInstitute(request.getName());

		Institutes institute = getInstituteEntity(request.getUuid());

		if (request.getName() != null && !request.getName().isBlank()) {
			institute.setName(request.getName());
		}

		if (request.getAddress() != null && !request.getAddress().isBlank()) {
			institute.setAddress(request.getAddress());
		}

		log.info("Institute updated with uuid={}", request.getUuid());
		return instituteMapper.toResponse(institute);
	}

	@Override
	public Institutes getInstituteEntity(UUID uuid) throws NotFoundException {
		Institutes institute = instituteRepository.findByUuidAndIsActiveTrue(uuid)
				.orElseThrow(() -> new NotFoundException("No institute found with uuid " + uuid));

		return institute;
	}

	@Override
	public InstituteResponseDTO getInstitute(UUID uuid) throws NotFoundException {
		return instituteMapper.toResponse(getInstituteEntity(uuid));
	}

	@Override
	public Page<InstituteResponseDTO> getAllInstitute(int pageNo, int pageSize, String sortBy, String sortDir) {
		// TODO Auto-generated method stub

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		Page<Institutes> institutes = instituteRepository.findAllByIsActiveTrue(pageable);

		return institutes.map(instituteMapper::toResponse);
	}

	@Override
	public void deleteInstitute(UUID uuid) throws NotFoundException {
		getInstituteEntity(uuid).setIsActive(false);
		log.info("Institute soft deleted with uuid={}", uuid);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return instituteRepository.existsByUuidAndIsActiveTrue(uuid);
	}

	@Override
	public void validateInstitute(String name) throws ConflictException {

		if (instituteRepository.existsByNameIgnoreCaseAndIsActiveTrue(name)) {
			log.warn("institute with name {} already exists", name);
			throw new ConflictException("Institute with same name already exists..");
		}

	}

}
