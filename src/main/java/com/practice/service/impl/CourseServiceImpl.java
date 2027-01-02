package com.practice.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.practice.dto.CourseRequestDTO;
import com.practice.dto.CourseResponseDTO;
import com.practice.dto.CourseSummaryDTO;
import com.practice.entity.Courses;
import com.practice.entity.Institutes;
import com.practice.entity.Students;
import com.practice.entity.Teachers;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.mapper.CourseMapper;
import com.practice.repository.CourseRepository;
import com.practice.repository.CourseSpecification;
import com.practice.repository.StudentRepository;
import com.practice.repository.TeacherRepository;
import com.practice.service.CourseService;
import com.practice.service.InstituteService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Throwable.class)
@Slf4j
public class CourseServiceImpl implements CourseService {
	private final CourseRepository courseRepository;
	private final TeacherRepository teacherRepository;
	private final StudentRepository studentRepository;
	private final InstituteService instituteService;
	private final CourseMapper courseMapper;

	@Override
	public CourseResponseDTO createCourse(Long id, CourseRequestDTO request)
			throws NotFoundException, ConflictException {

		Teachers teacher = teacherRepository.findByUser_id(id)
				.orElseThrow(() -> new UsernameNotFoundException("No user found with id " + id));

		Institutes institute = instituteService.getInstituteEntity(request.getInstituteUuid());

		request.setName(request.getName().trim());

		validateCourse(request.getName(), request.getInstituteUuid());

		Courses course = courseMapper.toEntity(request);
		course.setInstitute(institute);
		course.setTeacher(teacher);

		Courses saved = courseRepository.save(course);
		log.info("Course created with uuid={}", saved.getUuid());

		return courseMapper.toResponse(saved);
	}

	@Override
	public CourseResponseDTO updateCourse(CourseRequestDTO request) throws NotFoundException, ConflictException {

		Courses course = getCourseEntity(request.getUuid());

		request.setName(request.getName().trim());

		validateCourse(request.getName(), request.getInstituteUuid());

		if (request.getName() != null && !request.getName().isBlank()) {
			course.setName(request.getName());
		}

		if (request.getDescription() != null && !request.getDescription().isBlank()) {
			course.setDescription(request.getDescription());
		}

		log.info("Course updated with uuid={}", request.getUuid());
		return courseMapper.toResponse(course);
	}

	@Override
	public Courses getCourseEntity(UUID uuid) throws NotFoundException {
		Courses course = courseRepository.findByUuidAndIsActiveTrue(uuid)
				.orElseThrow(() -> new NotFoundException("No course found with uuid " + uuid));

		return course;
	}

	@Override
	public CourseResponseDTO getCourse(UUID uuid) throws NotFoundException {
		return courseMapper.toResponse(getCourseEntity(uuid));
	}

	@Override
	public Page<CourseSummaryDTO> getAllCourse(String search, String description, int pageNo, int pageSize,
			String sortBy, String sortDir) {

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		Page<Courses> courses = courseRepository.findAll(CourseSpecification.search(search, description), pageable);

		return courses.map(courseMapper::toSummary);
	}

	@Override
	public void deleteCourse(UUID uuid) throws NotFoundException {
		getCourseEntity(uuid).setIsActive(false);
		log.info("Course soft deleted with uuid={}", uuid);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return courseRepository.existsByUuidAndIsActiveTrue(uuid);
	}

	@Override
	public boolean enrollStudent(UUID courseUuid, UUID studentUuid) throws NotFoundException {

		Students student = studentRepository.findByUuid(studentUuid)
				.orElseThrow(() -> new NotFoundException("No student with uuid: " + studentUuid));

		Courses course = getCourseEntity(courseUuid);

		course.getStudents().add(student);
		log.info("Student uuid={} enrolled in course uuid={}", studentUuid, courseUuid);

		return true;
	}

	@Override
	public void validateCourse(String name, UUID instituteUuid) throws ConflictException {
		if (courseRepository.existsByNameIgnoreCaseAndInstitute_UuidAndIsActiveTrue(name, instituteUuid)) {
			log.warn("course {} already exists in same institute having uuid {}", name, instituteUuid);
			throw new ConflictException("Course name exists in same institute.");
		}
	}

}
