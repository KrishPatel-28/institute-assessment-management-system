package com.practice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.AdminRequestDTO;
import com.practice.dto.AdminResponseDTO;
import com.practice.exception.ConflictException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.impl.AdminService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.practice.util.SwaggerConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
@Slf4j
@Tag(name = SwaggerConstants.Admins.TAG_NAME, description = SwaggerConstants.Admins.DESCRIPTION)
@SecurityRequirements
public class AdminController {
	private final AdminService adminService;

	@Operation(summary = SwaggerConstants.Admins.CREATE_SUMMARY, description = SwaggerConstants.Admins.CREATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.RESPONSE_409, content = @Content)
	@PostMapping
	public ResponseEntity<Object> createAdmin(@RequestBody AdminRequestDTO request) throws ConflictException {

		log.info("Create admin request received");
		AdminResponseDTO admin = adminService.insertAdmin(request);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(admin)
				.setMessage("Admin created successfully..").create();
	}

}