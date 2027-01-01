package com.practice.responseHandler;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.practice.locale.MessageByLocaleService;

import lombok.RequiredArgsConstructor;

/**
 * Single place that turns (data, message key) into the common response
 * envelope. Replaces the private respond(...) helper that was copy-pasted into
 * every controller and which, in several list endpoints, forgot to resolve the
 * message key (clients received "course.fetched" instead of the text).
 */
@Component
@RequiredArgsConstructor
public class ApiResponseFactory {

    private final MessageByLocaleService messageByLocaleService;

    public ResponseEntity<Object> ok(final Object data, final String messageKey) {
	return build(HttpStatus.OK, data, messageKey);
    }

    public ResponseEntity<Object> page(final Page<?> page, final String messageKey) {
	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(page)
		.setMessage(messageByLocaleService.getMessage(messageKey, null)).create();
    }

    private ResponseEntity<Object> build(final HttpStatus status, final Object data, final String messageKey) {
	return new GenericResponseHandlers.Builder().setStatus(status).setData(data)
		.setMessage(messageByLocaleService.getMessage(messageKey, null)).create();
    }
}
