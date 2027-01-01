package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.UserRequestDTO;
import com.practice.dto.UserResponseDTO;
import com.practice.entity.Users;

@Configuration
public class UserMapper {
    public Users toEntity(UserRequestDTO request) {
	Users user = new Users();
	BeanUtils.copyProperties(request, user);
	return user;
    }

    public UserResponseDTO toResponse(Users user) {
	UserResponseDTO response = new UserResponseDTO();
	BeanUtils.copyProperties(user, response);
	return response;
    }
}
