package com.practice.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.CourseRequestDTO;
import com.practice.dto.CourseResponseDTO;
import com.practice.dto.CourseSummaryDTO;
import com.practice.entity.UserPrincipal;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.CourseService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/courses")
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = SwaggerConstants.Courses.TAG_NAME, description = SwaggerConstants.Courses.DESCRIPTION)
@Slf4j
public class CourseController {
	private final CourseService courseService;

	@Operation(summary = SwaggerConstants.Courses.CREATE_SUMMARY, description = SwaggerConstants.Courses.CREATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_404, description = SwaggerConstants.RESPONSE_404, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Courses.RESPONSE_409, content = @Content)
	@PostMapping
	public ResponseEntity<Object> createCourse(@Validated(value = OnCreate.class) @RequestBody CourseRequestDTO request,
			Authentication authentication) throws NotFoundException, ConflictException {

		log.info("Create course request received");
		UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

		Long id = userPrincipal.getId();

		CourseResponseDTO response = courseService.createCourse(id, request);

		return respond(response, "course created with uuid " + response.getUuid());
	}

	@Operation(summary = SwaggerConstants.Courses.UPDATE_SUMMARY, description = SwaggerConstants.Courses.UPDATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Courses.RESPONSE_409, content = @Content)
	@PutMapping
	@PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#request.uuid, authentication)")
	public ResponseEntity<Object> updateCourse(@Validated(value = OnUpdate.class) @RequestBody CourseRequestDTO request)
			throws NotFoundException, ConflictException {
		log.info("Update course request received for uuid={}", request.getUuid());
		CourseResponseDTO response = courseService.updateCourse(request);

		return respond(response, "course updated successfully");
	}

	@Operation(summary = SwaggerConstants.Courses.GET_ALL_SUMMARY, description = SwaggerConstants.Courses.GET_ALL_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping
	public ResponseEntity<Object> getCourse(
			@Parameter(description = SwaggerConstants.Courses.NAME_FILTER) @RequestParam(required = false) String name,
			@Parameter(description = SwaggerConstants.Courses.DESCRIPTION_FILTER) @RequestParam(required = false) String description,
			@Parameter(description = SwaggerConstants.Common.PAGE_NO_DESCRIPTION) @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = SwaggerConstants.Common.PAGE_SIZE_DESCRIPTION) @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = SwaggerConstants.Common.SORT_BY_DESCRIPTION) @RequestParam(defaultValue = "name") String sortBy,
			@Parameter(description = SwaggerConstants.Common.SORT_DIR_DESCRIPTION) @RequestParam(defaultValue = "asc") String sortDir) {

		log.debug("Fetch courses request: pageNo={}, pageSize={}", pageNo, pageSize);
		Page<CourseSummaryDTO> courses = courseService.getAllCourse(name, description, pageNo, pageSize, sortBy,
				sortDir);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(courses)
				.setMessage("courses fetched  successfully").setPageNumber(courses.getNumber())
				.setTotalPages(courses.getTotalPages()).setHasPreviousPage(courses.hasPrevious())
				.setHasNextPage(courses.hasNext()).setTotalCount(courses.getTotalElements())
				.setPageSize((long) courses.getSize()).create();
	}

	@Operation(summary = SwaggerConstants.Courses.GET_ONE_SUMMARY, description = SwaggerConstants.Courses.GET_ONE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping("/{uuid}")
	@PreAuthorize("(hasRole('TEACHER') and @courseAuthorization.isOwner(#uuid, authentication)) or "
			+ "(hasRole('STUDENT') and @courseAuthorization.hasAccess(#uuid, authentication))")
	public ResponseEntity<Object> getCourse(@PathVariable UUID uuid) throws NotFoundException {
		log.debug("Fetch course request for uuid={}", uuid);
		CourseResponseDTO course = courseService.getCourse(uuid);

		return respond(course, "course fetched with uuid " + uuid);
	}

	@Operation(summary = SwaggerConstants.Courses.DELETE_SUMMARY, description = SwaggerConstants.Courses.DELETE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@DeleteMapping("/{uuid}")
	@PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> deleteCourse(@PathVariable UUID uuid) throws NotFoundException {

		log.info("Delete course request received for uuid={}", uuid);
		courseService.deleteCourse(uuid);

		return respond(null, "course with uuid " + uuid + " deleted successfully");
	}

	@Operation(summary = SwaggerConstants.Courses.ENROLL_SUMMARY, description = SwaggerConstants.Courses.ENROLL_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_404, description = SwaggerConstants.RESPONSE_404, content = @Content)
	@PostMapping("/enroll-student/{courseUuid}/{studentUuid}")
	@PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#courseUuid, authentication)")
	public ResponseEntity<Object> enrollStudent(@PathVariable UUID courseUuid, @PathVariable UUID studentUuid)
			throws NotFoundException {
		log.info("Enroll request: studentUuid={}, courseUuid={}", studentUuid, courseUuid);
		return respond(courseService.enrollStudent(courseUuid, studentUuid), "Student enrolled successfully..");
	}

	private ResponseEntity<Object> respond(Object data, String message) {
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(data).setMessage(message)
				.create();
	}
}
