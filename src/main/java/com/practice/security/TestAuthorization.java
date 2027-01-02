package com.practice.security;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.practice.entity.Tests;
import com.practice.entity.UserPrincipal;
import com.practice.entity.Users;
import com.practice.repository.TestRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component("testAuthorization")
@RequiredArgsConstructor
@Slf4j
public class TestAuthorization {
    private final TestRepository testRepository;

    public boolean isOwner(UUID uuid, Authentication authentication) {

	if (authentication == null || !authentication.isAuthenticated()) {
	    return false;
	}

	if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
	    return false;
	}

	Long authenticatedUserId = userPrincipal.getId();

	boolean allowed = testRepository.findByUuidAndIsActiveTrue(uuid).map(test -> isTestOwner(test, authenticatedUserId))
		.orElse(false);

	if (!allowed) {
	    log.warn("Ownership check failed: userId={}, test uuid={}", authenticatedUserId, uuid);
	}

	return allowed;
    }

    public boolean hasAccess(UUID uuid, Authentication authentication) {

	if (authentication == null || !authentication.isAuthenticated()) {
	    return false;
	}

	if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
	    return false;
	}

	Long authenticationUserId = userPrincipal.getId();

	boolean allowed = testRepository.findByUuidAndIsActiveTrue(uuid).map(test -> isTestStudent(test, authenticationUserId))
		.orElse(false);

	if (!allowed) {
	    log.warn("Access check failed: userId={}, test uuid={}", authenticationUserId, uuid);
	}

	return allowed;
    }

    private boolean isTestOwner(Tests test, Long authenticatedUserId) {
	return test.getCourse().getTeacher().getUser().getId() == authenticatedUserId;
    }

    private boolean isTestStudent(Tests test, Long authenticationUserId) {

	// mapped to users for comparing user id with authentication id
	List<Users> users = test.getCourse().getStudents().stream().map(student -> student.getUser()).toList();

	for (Users user : users) {
	    if (user.getId() == authenticationUserId) {
		return true;
	    }
	}

	return false;
    }
}
