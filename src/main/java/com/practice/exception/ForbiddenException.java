package com.practice.exception;

import org.springframework.http.HttpStatus;

/**
 * Checked exception thrown when the student access the chapter greater than
 * current chapter
 */
public class ForbiddenException extends BaseException {

    private static final long serialVersionUID = 6150211347268143025L;
    private static final HttpStatus status = HttpStatus.FORBIDDEN;

    public ForbiddenException(String message) {
	super(status, message);
    }

    public ForbiddenException() {
	super(status, "Access denied");
    }
}
