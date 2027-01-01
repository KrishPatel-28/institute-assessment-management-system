package com.practice.security;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.practice.entity.Questions;
import com.practice.entity.UserPrincipal;
import com.practice.entity.Users;
import com.practice.repository.QuestionRepository;

import lombok.RequiredArgsConstructor;

@Component("questionAuthorization")
@RequiredArgsConstructor
public class QuestionAuthorization {
    private final QuestionRepository questionRepository;

    public boolean isOwner(UUID uuid, Authentication authentication) {

	if (authentication == null || !authentication.isAuthenticated()) {
	    return false;
	}

	if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
	    return false;
	}

	Long authenticatedUserId = userPrincipal.getId();

	return questionRepository.findByUuidAndIsActiveTrue(uuid)
		.map(question -> isQuestionOwner(question, authenticatedUserId)).orElse(false);
    }

    public boolean hasAccess(UUID uuid, Authentication authentication) {

	if (authentication == null || !authentication.isAuthenticated()) {
	    return false;
	}

	if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
	    return false;
	}

	Long autheticatedUserId = userPrincipal.getId();

	return questionRepository.findByUuidAndIsActiveTrue(uuid)
		.map(question -> hasQuestionAccess(question, autheticatedUserId)).orElse(false);

    }

    private boolean hasQuestionAccess(Questions question, Long autheticatedUserId) {

	List<Users> users = question.getTest().getCourse().getStudents().stream().map(student -> student.getUser())
		.toList();

	for (Users user : users) {
	    if (user.getId() == autheticatedUserId) {
		return true;
	    }
	}

	return false;
    }

    private boolean isQuestionOwner(Questions question, Long authenticatedUserId) {
	return question.getTest().getCourse().getTeacher().getUser().getId() == authenticatedUserId;
    }
}
