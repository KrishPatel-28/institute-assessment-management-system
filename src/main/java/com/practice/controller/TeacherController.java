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

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @PostMapping
    public ResponseEntity<Object> createTeacher(@RequestBody TeacherRequestDTO request) throws ConflictException {

	TeacherResponseDTO teacher = teacherService.insertTeacher(request);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(teacher)
		.setMessage("Student created successfully..").create();
    }

}