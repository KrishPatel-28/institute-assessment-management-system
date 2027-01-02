package com.practice.security;

import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.practice.entity.Institutes;
import com.practice.entity.UserPrincipal;
import com.practice.repository.InstituteRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component("instituteAuthorization")
@RequiredArgsConstructor
@Slf4j
public class InstituteAuthorization {

    private final InstituteRepository instituteRepository;

    public boolean isOwner(UUID uuid, Authentication authentication) {

	if (authentication == null || !authentication.isAuthenticated()) {
	    return false;
	}

	if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
	    return false;
	}

	Long authenticatedUserId = userPrincipal.getId();

	boolean allowed = instituteRepository.findByUuidAndIsActiveTrue(uuid)
		.map(institute -> isInstituteOwner(institute, authenticatedUserId)).orElse(false);

	if (!allowed) {
	    log.warn("Ownership check failed: userId={}, institute uuid={}", authenticatedUserId, uuid);
	}

	return allowed;
    }

    private boolean isInstituteOwner(Institutes institute, Long authenticatedUserId) {
	return institute.getAdmin().getUser().getId() == authenticatedUserId;
    }
}