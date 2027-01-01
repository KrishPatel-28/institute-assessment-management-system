package com.practice.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.practice.exception.ValidationException;
import com.practice.locale.MessageByLocaleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Builds a Pageable from request parameters after validating them. Previously
 * every service built it inline, so a negative page, page size 0, or an unknown
 * sortBy value ended in an unhandled IllegalArgumentException /
 * PropertyReferenceException (HTTP 500), and a huge pageSize could load the
 * whole table.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PageableFactory {

    public static final int MAX_PAGE_SIZE = 100;

    private final MessageByLocaleService messageByLocaleService;

    public Pageable create(final int pageNo, final int pageSize, final String sortBy, final String sortDir)
	    throws ValidationException {
	if (pageNo < 0) {
	    log.warn("Rejected pagination: pageNo={}", pageNo);
	    throw new ValidationException(messageByLocaleService.getMessage("pagination.pageNo.invalid", null));
	}
	if (pageSize < 1 || pageSize > MAX_PAGE_SIZE) {
	    log.warn("Rejected pagination: pageSize={}", pageSize);
	    throw new ValidationException(
		    messageByLocaleService.getMessage("pagination.pageSize.invalid", new Object[] { MAX_PAGE_SIZE }));
	}

	final Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
	return PageRequest.of(pageNo, pageSize, sort);
    }
}
