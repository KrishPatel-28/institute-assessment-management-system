package com.practice.util;

/**
 * Central place for every Swagger/OpenAPI text. Controllers and DTOs only
 * reference these constants, never string literals.
 */
public final class SwaggerConstants {

    private SwaggerConstants() {
    }

    public static final String API_TITLE = "Institute Assesment Management Platform";
    public static final String API_DESCRIPTION = "Backend API for institutes, courses, tests and questions";
    public static final String API_VERSION = "1.0";

    public static final String RESPONSE_CODE_200 = "200";
    public static final String RESPONSE_CODE_201 = "201";
    public static final String RESPONSE_CODE_400 = "400";
    public static final String RESPONSE_CODE_403 = "403";
    public static final String RESPONSE_CODE_404 = "404";
    public static final String RESPONSE_CODE_409 = "409";

    public static final String RESPONSE_400 = "Invalid request payload or query parameters";

    /**
     * Shared query parameter descriptions for every paginated endpoint
     */
    public static final class Common {
	private Common() {
	}

	public static final String PAGE_NO_DESCRIPTION = "Zero based page index";
	public static final String PAGE_SIZE_DESCRIPTION = "Number of records per page (1 to 100)";
	public static final String SORT_BY_DESCRIPTION = "Field to sort by, allowed values are listed in the endpoint description";
	public static final String SORT_DIR_DESCRIPTION = "Sort direction: asc or desc";
    }

    public static final class Institutes {
	private Institutes() {
	}

	public static final String TAG_NAME = "Institute Controller";
	public static final String DESCRIPTION = "APIs related all the operation on Institute";
    }

    public static final class Courses {
	private Courses() {
	}

	public static final String TAG_NAME = "Course Controller";
	public static final String DESCRIPTION = "APIs related all the operation on Course";
    }

    public static final class Tests {
	private Tests() {
	}

	public static final String TAG_NAME = "Test Controller";
	public static final String DESCRIPTION = "APIs related all the operation on Test";
    }

    public static final class Questions {
	private Questions() {
	}

	public static final String TAG_NAME = "Question Controller";
	public static final String DESCRIPTION = "APIs related all the operation on Question";
    }
}
