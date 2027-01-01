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
import com.practice.exception.NotFoundException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.CourseService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/courses")
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = SwaggerConstants.Courses.TAG_NAME, description = SwaggerConstants.Courses.DESCRIPTION)
public class CourseController {
    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<Object> createCourse(@Validated(value = OnCreate.class) @RequestBody CourseRequestDTO request,
	    Authentication authentication) throws NotFoundException {

	UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

	Long id = userPrincipal.getId();

	CourseResponseDTO response = courseService.createCourse(id, request);

	return respond(response, "course created with uuid " + response.getUuid());
    }

    @PutMapping
    @PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#request.uuid, authentication)")
    public ResponseEntity<Object> updateCourse(@Validated(value = OnUpdate.class) @RequestBody CourseRequestDTO request)
	    throws NotFoundException {
	CourseResponseDTO response = courseService.updateCourse(request);

	return respond(response, "course updated successfully");
    }

    @GetMapping
    public ResponseEntity<Object> getCourse(@RequestParam(required = false) String name,
	    @RequestParam(required = false) String description, @RequestParam(defaultValue = "0") int pageNo,
	    @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "name") String sortBy,
	    @RequestParam(defaultValue = "asc") String sortDir) {

	Page<CourseSummaryDTO> courses = courseService.getAllCourse(name, description, pageNo, pageSize, sortBy,
		sortDir);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(courses)
		.setMessage("courses fetched  successfully").setPageNumber(courses.getNumber())
		.setTotalPages(courses.getTotalPages()).setHasPreviousPage(courses.hasPrevious())
		.setHasNextPage(courses.hasNext()).setTotalCount(courses.getTotalElements())
		.setPageSize((long) courses.getSize()).create();
    }

    @GetMapping("/{uuid}")
    @PreAuthorize("(hasRole('TEACHER') and @courseAuthorization.isOwner(#uuid, authentication)) or "
	    + "(hasRole('STUDENT') and @courseAuthorization.hasAccess(#uuid, authentication))")
    public ResponseEntity<Object> getCourse(@PathVariable UUID uuid) throws NotFoundException {
	CourseResponseDTO course = courseService.getCourse(uuid);

	return respond(course, "course fetched with uuid " + uuid);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> deleteCourse(@PathVariable UUID uuid) throws NotFoundException {

	courseService.deleteCourse(uuid);

	return respond(null, "course with uuid " + uuid + " deleted successfully");
    }

    @PostMapping("/enroll-student/{courseUuid}/{studentUuid}")
    @PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#courseUuid, authentication)")
    public ResponseEntity<Object> enrollStudent(@PathVariable UUID courseUuid, @PathVariable UUID studentUuid)
	    throws NotFoundException {
	return respond(courseService.enrollStudent(courseUuid, studentUuid), "Student enrolled successfully..");
    }

    private ResponseEntity<Object> respond(Object data, String message) {
	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(data).setMessage(message)
		.create();
    }
}
