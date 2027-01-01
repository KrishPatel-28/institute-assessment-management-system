package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.StudentRequestDTO;
import com.practice.dto.StudentResponseDTO;
import com.practice.entity.Students;
import com.practice.entity.Users;
import com.practice.enums.Roles;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class StudentMapper {
    private final UserMapper userMapper;

    public Students toEntity(StudentRequestDTO request) {
	Students student = new Students();
	BeanUtils.copyProperties(request, student);

	Users user = new Users();

	user.setUserName(request.getUserName());
	user.setPassword(request.getPassword());
	user.setRole(Roles.STUDENT);

	student.setUser(user);

	return student;
    }

    public StudentResponseDTO toResponse(Students student) {
	StudentResponseDTO response = new StudentResponseDTO();
	BeanUtils.copyProperties(student, response);

	response.setUser(userMapper.toResponse(student.getUser()));

	return response;
    }
}
