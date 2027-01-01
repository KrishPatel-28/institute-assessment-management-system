package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.TeacherRequestDTO;
import com.practice.dto.TeacherResponseDTO;
import com.practice.entity.Teachers;
import com.practice.entity.Users;
import com.practice.enums.Roles;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class TeacherMapper {
    private final UserMapper userMapper;

    public Teachers toEntity(TeacherRequestDTO request) {
	Teachers teacher = new Teachers();
	BeanUtils.copyProperties(request, teacher);

	Users user = new Users();

	user.setUserName(request.getUserName());
	user.setPassword(request.getPassword());
	user.setRole(Roles.TEACHER);

	teacher.setUser(user);

	return teacher;
    }

    public TeacherResponseDTO toResponse(Teachers teacher) {
	TeacherResponseDTO response = new TeacherResponseDTO();
	BeanUtils.copyProperties(teacher, response);

	response.setUser(userMapper.toResponse(teacher.getUser()));

	return response;
    }
}
