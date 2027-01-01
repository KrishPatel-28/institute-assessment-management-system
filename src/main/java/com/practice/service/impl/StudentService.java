package com.practice.service.impl;

import org.springframework.stereotype.Service;

import com.practice.dto.StudentRequestDTO;
import com.practice.dto.StudentResponseDTO;
import com.practice.entity.Students;
import com.practice.exception.ConflictException;
import com.practice.mapper.StudentMapper;
import com.practice.repository.StudentRepository;
import com.practice.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Throwable.class)
public class StudentService {
    private final UserService userService;
    private final UsersRepository usersRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentResponseDTO insertStudent(StudentRequestDTO request) throws ConflictException {

	if (userService.existsByUserName(request.getUserName())) {
	    throw new ConflictException("username already exists");
	}

	Students student = studentMapper.toEntity(request);

	student.setUser(usersRepository.save(student.getUser()));

	Students save = studentRepository.save(student);

	StudentResponseDTO response = studentMapper.toResponse(save);
	response.getUser().setToken(userService.validateUser(save.getUser()));

	return response;
    }
}
