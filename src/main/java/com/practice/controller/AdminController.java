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

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @PostMapping
    public ResponseEntity<Object> createAdmin(@RequestBody AdminRequestDTO request) throws ConflictException {

	AdminResponseDTO admin = adminService.insertAdmin(request);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(admin)
		.setMessage("Student created successfully..").create();
    }

}