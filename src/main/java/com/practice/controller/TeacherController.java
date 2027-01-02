package com.practice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.TeacherRequestDTO;
import com.practice.dto.TeacherResponseDTO;
import com.practice.exception.ConflictException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.impl.TeacherService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.practice.util.SwaggerConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
@Slf4j
@Tag(name = SwaggerConstants.Teachers.TAG_NAME, description = SwaggerConstants.Teachers.DESCRIPTION)
@SecurityRequirements
public class TeacherController {
    private final TeacherService teacherService;

    @Operation(summary = SwaggerConstants.Teachers.CREATE_SUMMARY, description = SwaggerConstants.Teachers.CREATE_DESCRIPTION)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.RESPONSE_409, content = @Content)
    @PostMapping
    public ResponseEntity<Object> createTeacher(@RequestBody TeacherRequestDTO request) throws ConflictException {

	log.info("Create teacher request received");
	TeacherResponseDTO teacher = teacherService.insertTeacher(request);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(teacher)
		.setMessage("Student created successfully..").create();
    }

}