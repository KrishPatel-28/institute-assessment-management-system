package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.AdminRequestDTO;
import com.practice.dto.AdminResponseDTO;
import com.practice.entity.Admins;
import com.practice.entity.Users;
import com.practice.enums.Roles;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class AdminMapper {
    private final UserMapper userMapper;

    public Admins toEntity(AdminRequestDTO request) {
	Admins admin = new Admins();
	BeanUtils.copyProperties(request, admin);

	Users user = new Users();

	user.setUserName(request.getUserName());
	user.setPassword(request.getPassword());
	user.setRole(Roles.ADMIN);

	admin.setUser(user);

	return admin;
    }

    public AdminResponseDTO toResponse(Admins admin) {
	AdminResponseDTO response = new AdminResponseDTO();
	BeanUtils.copyProperties(admin, response);

	response.setUser(userMapper.toResponse(admin.getUser()));

	return response;
    }
}
