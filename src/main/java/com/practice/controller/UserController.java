package com.practice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.UserRequestDTO;
import com.practice.dto.UserResponseDTO;
import com.practice.exception.ConflictException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.impl.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.practice.util.SwaggerConstants;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = SwaggerConstants.Users.TAG_NAME, description = SwaggerConstants.Users.DESCRIPTION)
@SecurityRequirements
public class UserController {
    private final UserService userService;

    @Operation(summary = SwaggerConstants.Users.LOGIN_SUMMARY, description = SwaggerConstants.Users.LOGIN_DESCRIPTION)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401_LOGIN, content = @Content)
    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody UserRequestDTO request) {

	log.info("Login request received");
	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(userService.validateUser(request))
		.setMessage("Login successful").create();
    }

    @Operation(summary = SwaggerConstants.Users.REGISTER_SUMMARY, description = SwaggerConstants.Users.REGISTER_DESCRIPTION)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
    @ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.RESPONSE_409, content = @Content)
    @PostMapping("/register")
    public ResponseEntity<Object> register(@RequestBody UserRequestDTO request) throws ConflictException {

	log.info("User registration request received");
	UserResponseDTO user = userService.createUser(request);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(user)
		.setMessage("Registeration successful").create();
    }
}
