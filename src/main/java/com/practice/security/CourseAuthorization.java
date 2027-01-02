package com.practice.security;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.practice.entity.Courses;
import com.practice.entity.UserPrincipal;
import com.practice.entity.Users;
import com.practice.repository.CourseRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component("courseAuthorization")
@RequiredArgsConstructor
public class CourseAuthorization {
    private final CourseRepository courseRepository;

    public boolean isOwner(UUID uuid, Authentication authentication) {

	if (authentication == null || !authentication.isAuthenticated()) {
	    return false;
	}

	if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
	    return false;
	}

	Long authenticatedUserId = userPrincipal.getId();

	boolean allowed = courseRepository.findByUuidAndIsActiveTrue(uuid)
		.map(course -> isCourseOwner(course, authenticatedUserId)).orElse(false);

	if (!allowed) {
	    log.warn("Ownership check failed: userId={}, course uuid={}", authenticatedUserId, uuid);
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

	boolean allowed = courseRepository.findByUuidAndIsActiveTrue(uuid)
		.map(course -> isCourseStudent(course, authenticationUserId)).orElse(false);

	if (!allowed) {
	    log.warn("Access check failed: userId={}, course uuid={}", authenticationUserId, uuid);
	}

	return allowed;
    }

    private boolean isCourseOwner(Courses course, Long authenticatedUserId) {

	return course.getTeacher().getUser().getId() == authenticatedUserId;
    }

    private boolean isCourseStudent(Courses course, Long authenticationUserId) {

	// mapped to users for comparing user id with authentication id
	List<Users> users = course.getStudents().stream().map(student -> student.getUser()).toList();

	for (Users user : users) {
	    if (user.getId() == authenticationUserId) {
		return true;
	    }
	}

	return false;
    }
}
