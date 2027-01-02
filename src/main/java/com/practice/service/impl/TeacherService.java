package com.practice.service.impl;

import org.springframework.stereotype.Service;

import com.practice.dto.TeacherRequestDTO;
import com.practice.dto.TeacherResponseDTO;
import com.practice.entity.Teachers;
import com.practice.exception.ConflictException;
import com.practice.mapper.TeacherMapper;
import com.practice.repository.TeacherRepository;
import com.practice.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Throwable.class)
@Slf4j
public class TeacherService {
    private final UserService userService;
    private final UsersRepository usersRepository;
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherResponseDTO insertTeacher(TeacherRequestDTO request) throws ConflictException {

	if (userService.existsByUserName(request.getUserName())) {
	    throw new ConflictException("username already exists");
	}

	Teachers teacher = teacherMapper.toEntity(request);

	teacher.setUser(usersRepository.save(teacher.getUser()));

	Teachers save = teacherRepository.save(teacher);
	log.info("Teacher created with id={}", save.getId());

	TeacherResponseDTO response = teacherMapper.toResponse(save);
	response.getUser().setToken(userService.validateUser(save.getUser()));

	return response;
    }
}
