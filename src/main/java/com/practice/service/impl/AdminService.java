package com.practice.service.impl;

import org.springframework.stereotype.Service;

import com.practice.dto.AdminRequestDTO;
import com.practice.dto.AdminResponseDTO;
import com.practice.entity.Admins;
import com.practice.exception.ConflictException;
import com.practice.mapper.AdminMapper;
import com.practice.repository.AdminRepository;
import com.practice.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Throwable.class)
@Slf4j
public class AdminService {
    private final UserService userService;
    private final UsersRepository usersRepository;
    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper;

    public AdminResponseDTO insertAdmin(AdminRequestDTO request) throws ConflictException {

	if (userService.existsByUserName(request.getUserName())) {
	    throw new ConflictException("username already exists");
	}

	Admins admin = adminMapper.toEntity(request);

	admin.setUser(usersRepository.save(admin.getUser()));

	Admins save = adminRepository.save(admin);
	log.info("Admin created with id={}", save.getId());

	AdminResponseDTO response = adminMapper.toResponse(save);
	response.getUser().setToken(userService.validateUser(save.getUser()));

	return response;
    }
}
