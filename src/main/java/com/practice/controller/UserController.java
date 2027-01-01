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

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody UserRequestDTO request) {

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(userService.validateUser(request))
		.setMessage("Login successful").create();
    }

    @PostMapping("/register")
    public ResponseEntity<Object> register(@RequestBody UserRequestDTO request) throws ConflictException {

	UserResponseDTO user = userService.createUser(request);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(user)
		.setMessage("Registeration successful").create();
    }
}
