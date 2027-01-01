package com.practice.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.practice.entity.UserPrincipal;
import com.practice.entity.Users;
import com.practice.repository.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MyUserDetailsService implements UserDetailsService {
    private final UsersRepository usersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

	Users user = usersRepository.findByUserNameAndIsActiveTrue(username)
		.orElseThrow(() -> new UsernameNotFoundException("User not found"));

	return new UserPrincipal(user);
    }

}
