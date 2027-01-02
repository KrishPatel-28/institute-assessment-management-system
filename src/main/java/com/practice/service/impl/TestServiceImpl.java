package com.practice.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.practice.dto.TestRequestDTO;
import com.practice.dto.TestResponseDTO;
import com.practice.dto.TestSummaryDTO;
import com.practice.entity.Courses;
import com.practice.entity.Tests;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.mapper.TestMapper;
import com.practice.repository.TestRepository;
import com.practice.service.CourseService;
import com.practice.service.TestService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TestServiceImpl implements TestService {
	private final TestRepository testRepository;
	private final CourseService courseService;
	private final TestMapper testMapper;

	@Override
	public TestResponseDTO createTest(TestRequestDTO request) throws NotFoundException, ConflictException {

		Courses course = courseService.getCourseEntity(request.getCourseUuid());

		request.setName(request.getName().trim());
		validateTest(request.getName(), request.getCourseUuid());

		Tests test = testMapper.toEntity(request);
		test.setCourse(course);

		Tests saved = testRepository.save(test);
		log.info("Test created with uuid={}", saved.getUuid());

		return testMapper.toResponse(saved);
	}

	@Override
	public TestResponseDTO updateTest(TestRequestDTO request) throws NotFoundException, ConflictException {

		Tests test = getTestEntity(request.getUuid());

		request.setName(request.getName().trim());
		validateTest(request.getName(), request.getCourseUuid());

		if (request.getName() != null && !request.getName().isBlank()) {
			test.setName(request.getName());
		}

		log.info("Test updated with uuid={}", request.getUuid());
		return testMapper.toResponse(test);
	}

	@Override
	public Tests getTestEntity(UUID uuid) throws NotFoundException {
		Tests test = testRepository.findByUuidAndIsActiveTrue(uuid)
				.orElseThrow(() -> new NotFoundException("No test found with uuid " + uuid));

		return test;
	}

	@Override
	public TestResponseDTO getTest(UUID uuid) throws NotFoundException {
		return testMapper.toResponse(getTestEntity(uuid));
	}

	@Override
	public Page<TestSummaryDTO> getAllTest(int pageNo, int pageSize, String sortBy, String sortDir) {
		// TODO Auto-generated method stub

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		Page<Tests> tests = testRepository.findAllByIsActiveTrue(pageable);

		return tests.map(testMapper::toSummary);
	}

	@Override
	public void deleteTest(UUID uuid) throws NotFoundException {
		getTestEntity(uuid).setIsActive(false);
		log.info("Test soft deleted with uuid={}", uuid);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return testRepository.existsByUuidAndIsActiveTrue(uuid);
	}

	@Override
	public void validateTest(String name, UUID courseUuid) throws ConflictException {
		if (testRepository.existsByNameIgnoreCaseAndCourse_UuidAndIsActiveTrue(name, courseUuid)) {
			log.warn("test {} already exists in same course having uuid {}", name, courseUuid);
			throw new ConflictException("test with same name already exists in same course");
		}
	}
}
