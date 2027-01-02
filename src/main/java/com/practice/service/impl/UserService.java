package com.practice.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.practice.dto.UserRequestDTO;
import com.practice.dto.UserResponseDTO;
import com.practice.entity.Users;
import com.practice.exception.ConflictException;
import com.practice.mapper.UserMapper;
import com.practice.repository.UsersRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Throwable.class)
@Slf4j
public class UserService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final UsersRepository usersRepository;

    public String validateUser(UserRequestDTO request) {

	Users user = userMapper.toEntity(request);

	authenticationManager
		.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
		log.info("User authenticated successfully");

	return jwtService.generateToken(user.getUserName());
    }

    public String validateUser(Users user) {

	authenticationManager
		.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));

	return jwtService.generateToken(user.getUserName());
    }

    public UserResponseDTO createUser(UserRequestDTO request) throws ConflictException {

	if (existsByUserName(request.getUserName())) {
	    throw new ConflictException("username already exists");
	}

	Users user = userMapper.toEntity(request);
	Users save = usersRepository.save(user);
	log.info("User registered with id={}", save.getId());

	UserResponseDTO response = userMapper.toResponse(save);
	response.setToken(validateUser(request));

	return response;

    }

    public boolean existsByUserName(String userName) {
	return usersRepository.existsByUserNameAndIsActiveTrue(userName);
    }
}
