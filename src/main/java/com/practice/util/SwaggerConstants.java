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

	public static final String RESPONSE_CODE_401 = "401";
	public static final String RESPONSE_200 = "Request completed successfully";
	public static final String RESPONSE_401 = "Logged in user is not allowed to perform this action, or the record is not accessible";
	public static final String RESPONSE_401_LOGIN = "Invalid credentials";
	public static final String RESPONSE_403 = "Authentication token is missing";
	public static final String RESPONSE_404 = "Referenced record was not found";
	public static final String RESPONSE_409 = "Username already exists";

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

		public static final String CREATE_SUMMARY = "Create an institute";
		public static final String CREATE_DESCRIPTION = "Creates an institute owned by the logged in admin";
		public static final String UPDATE_SUMMARY = "Update an institute";
		public static final String UPDATE_DESCRIPTION = "Only the owner can update. Blank fields are ignored";
		public static final String GET_ALL_SUMMARY = "List institutes";
		public static final String GET_ALL_DESCRIPTION = "Returns a page of active records. Sort fields: name, address, createdAt";
		public static final String GET_ONE_SUMMARY = "Get an institute";
		public static final String GET_ONE_DESCRIPTION = "Only the owner can view it";
		public static final String DELETE_SUMMARY = "Delete an institute";
		public static final String DELETE_DESCRIPTION = "Soft delete, only by the owner";
		public static final String UPLOAD_IMAGE_SUMMARY = "Upload an institute image";
		public static final String UPLOAD_IMAGE_DESCRIPTION = "Accepts jpg, jpeg or png up to 2MB";
		public static final String GET_IMAGES_SUMMARY = "List institute images";
		public static final String GET_IMAGES_DESCRIPTION = "Returns a page of images. Sort fields: createdAt, originalName. Order is currently always descending";

		public static final String RESPONSE_409 = "Institute name already exists";
	}

	public static final class Courses {
		private Courses() {
		}

		public static final String TAG_NAME = "Course Controller";
		public static final String DESCRIPTION = "APIs related all the operation on Course";

		public static final String CREATE_SUMMARY = "Create a course";
		public static final String CREATE_DESCRIPTION = "Creates a course under an institute for the logged in teacher";
		public static final String UPDATE_SUMMARY = "Update a course";
		public static final String UPDATE_DESCRIPTION = "Only the owning teacher can update. Blank fields are ignored";
		public static final String GET_ALL_SUMMARY = "Search courses";
		public static final String GET_ALL_DESCRIPTION = "Returns a page of active records. Sort fields: name, description, createdAt";
		public static final String GET_ONE_SUMMARY = "Get a course";
		public static final String GET_ONE_DESCRIPTION = "For the owning teacher or an enrolled student";
		public static final String DELETE_SUMMARY = "Delete a course";
		public static final String DELETE_DESCRIPTION = "Soft delete, only by the owning teacher";
		public static final String ENROLL_SUMMARY = "Enroll a student";
		public static final String ENROLL_DESCRIPTION = "Adds a student to a course";

		public static final String NAME_FILTER = "Filter courses by name";
		public static final String DESCRIPTION_FILTER = "Filter courses by description";

		public static final String RESPONSE_409 = "Course name with same institute already exists";

	}

	public static final class Tests {
		private Tests() {
		}

		public static final String TAG_NAME = "Test Controller";
		public static final String DESCRIPTION = "APIs related all the operation on Test";

		public static final String CREATE_SUMMARY = "Create a test";
		public static final String CREATE_DESCRIPTION = "Creates a test in a course owned by the logged in teacher";
		public static final String UPDATE_SUMMARY = "Update a test";
		public static final String UPDATE_DESCRIPTION = "Only the owning teacher can update";
		public static final String GET_ALL_SUMMARY = "List tests";
		public static final String GET_ALL_DESCRIPTION = "Returns a page of active records. Sort fields: name, createdAt";
		public static final String GET_ONE_SUMMARY = "Get a test";
		public static final String GET_ONE_DESCRIPTION = "For the owning teacher or an enrolled student";
		public static final String DELETE_SUMMARY = "Delete a test";
		public static final String DELETE_DESCRIPTION = "Soft delete, only by the owning teacher";
		public static final String GET_QUESTIONS_SUMMARY = "List questions of a test";
		public static final String GET_QUESTIONS_DESCRIPTION = "Returns a page of active records. Sort fields: question, createdAt";

		public static final String RESPONSE_409 = "Test with same name already exists in course with provided uuid";
	}

	public static final class Questions {
		private Questions() {
		}

		public static final String TAG_NAME = "Question Controller";
		public static final String DESCRIPTION = "APIs related all the operation on Question";

		public static final String CREATE_SUMMARY = "Create a question";
		public static final String CREATE_DESCRIPTION = "Adds a question to a test owned by the logged in teacher";
		public static final String UPDATE_SUMMARY = "Update a question";
		public static final String UPDATE_DESCRIPTION = "Only the owning teacher can update";
		public static final String GET_ALL_SUMMARY = "List questions";
		public static final String GET_ALL_DESCRIPTION = "Returns a page of active records. Sort fields: question, createdAt";
		public static final String GET_ONE_SUMMARY = "Get a question";
		public static final String GET_ONE_DESCRIPTION = "For the owning teacher or an enrolled student";
		public static final String DELETE_SUMMARY = "Delete a question";
		public static final String DELETE_DESCRIPTION = "Soft delete, only by the owning teacher";

		public static final String RESPONSE_409 = "if the question already exists in same test with provided uuid";
	}

	public static final class Admins {
		private Admins() {
		}

		public static final String TAG_NAME = "Admin Controller";
		public static final String DESCRIPTION = "APIs related all the operation on Admin";

		public static final String CREATE_SUMMARY = "Create an admin";
		public static final String CREATE_DESCRIPTION = "Registers an admin and returns a JWT token";
	}

	public static final class Students {
		private Students() {
		}

		public static final String TAG_NAME = "Student Controller";
		public static final String DESCRIPTION = "APIs related all the operation on Student";

		public static final String CREATE_SUMMARY = "Create a student";
		public static final String CREATE_DESCRIPTION = "Registers a student and returns a JWT token";
	}

	public static final class Teachers {
		private Teachers() {
		}

		public static final String TAG_NAME = "Teacher Controller";
		public static final String DESCRIPTION = "APIs related all the operation on Teacher";

		public static final String CREATE_SUMMARY = "Create a teacher";
		public static final String CREATE_DESCRIPTION = "Registers a teacher and returns a JWT token";
	}

	public static final class Users {
		private Users() {
		}

		public static final String TAG_NAME = "User Controller";
		public static final String DESCRIPTION = "APIs related all the operation on User";

		public static final String LOGIN_SUMMARY = "Log in";
		public static final String LOGIN_DESCRIPTION = "Validates the credentials and returns a JWT token";
		public static final String REGISTER_SUMMARY = "Register a user";
		public static final String REGISTER_DESCRIPTION = "Creates a user and returns a JWT token";
	}

	public static final class Schemas {
		private Schemas() {
		}

		public static final String ADMIN_REQUEST = "Admin request payload";
		public static final String ADMIN_RESPONSE = "Admin response payload";
		public static final String COURSE_REQUEST = "Course request payload";
		public static final String COURSE_RESPONSE = "Course response payload";
		public static final String COURSE_SUMMARY = "Course summary payload";
		public static final String IMAGE_REQUEST = "Image request payload";
		public static final String IMAGE_RESPONSE = "Image response payload";
		public static final String INSTITUTE_REQUEST = "Institute request payload";
		public static final String INSTITUTE_RESPONSE = "Institute response payload";
		public static final String QUESTION_REQUEST = "Question request payload";
		public static final String QUESTION_RESPONSE = "Question response payload";
		public static final String STUDENT_REQUEST = "Student request payload";
		public static final String STUDENT_RESPONSE = "Student response payload";
		public static final String TEACHER_REQUEST = "Teacher request payload";
		public static final String TEACHER_RESPONSE = "Teacher response payload";
		public static final String TEST_REQUEST = "Test request payload";
		public static final String TEST_RESPONSE = "Test response payload";
		public static final String TEST_SUMMARY = "Test summary payload";
		public static final String USER_REQUEST = "User request payload";
		public static final String USER_RESPONSE = "User response payload";
	}

	public static final class Fields {
		private Fields() {
		}

		public static final String ADDRESS = "Postal address";
		public static final String CONTENT_TYPE = "MIME type of the file";
		public static final String COURSE = "Course details";
		public static final String COURSE_NAME = "Name of the course";
		public static final String COURSE_UUID = "Identifier of the course";
		public static final String DESCRIPTION = "Description";
		public static final String FILE = "Image file (jpg, jpeg or png)";
		public static final String INSTITUTE = "Institute details";
		public static final String INSTITUTE_NAME = "Name of the institute";
		public static final String INSTITUTE_UUID = "Identifier of the institute";
		public static final String NAME = "Name";
		public static final String ORIGINAL_NAME = "File name";
		public static final String PASSWORD = "Account password";
		public static final String QUESTION = "Question text";
		public static final String TEST = "Test details";
		public static final String TEST_UUID = "Identifier of the test";
		public static final String TOKEN = "JWT token";
		public static final String USER = "Login account details";
		public static final String USER_NAME = "Login username";
		public static final String UUID = "Unique identifier";
		public static final String UPDATE_UUID = "Unique identifier, required only for update";
	}
}
