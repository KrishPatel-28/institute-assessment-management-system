package com.practice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.StudentRequestDTO;
import com.practice.dto.StudentResponseDTO;
import com.practice.exception.ConflictException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.impl.StudentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.practice.util.SwaggerConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
@Tag(name = SwaggerConstants.Students.TAG_NAME, description = SwaggerConstants.Students.DESCRIPTION)
@SecurityRequirements
public class StudentController {
    private final StudentService studentService;

    @Operation(summary = SwaggerConstants.Students.CREATE_SUMMARY, description = SwaggerConstants.Students.CREATE_DESCRIPTION)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.RESPONSE_409, content = @Content)
    @PostMapping
    public ResponseEntity<Object> createStudent(@RequestBody StudentRequestDTO request) throws ConflictException {

	log.info("Create student request received");
	StudentResponseDTO student = studentService.insertStudent(request);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(student)
		.setMessage("Student created successfully..").create();
    }

}
