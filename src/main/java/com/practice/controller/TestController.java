package com.practice.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.QuestionResponseDTO;
import com.practice.dto.TestRequestDTO;
import com.practice.dto.TestResponseDTO;
import com.practice.dto.TestSummaryDTO;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.QuestionService;
import com.practice.service.TestService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/tests")
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = SwaggerConstants.Tests.TAG_NAME, description = SwaggerConstants.Tests.DESCRIPTION)
@Slf4j
public class TestController {
	private final TestService testService;
	private final QuestionService questionService;

	@Operation(summary = SwaggerConstants.Tests.CREATE_SUMMARY, description = SwaggerConstants.Tests.CREATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Tests.RESPONSE_409, content = @Content)
	@PostMapping
	@PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#request.courseUuid,authentication)")
	public ResponseEntity<Object> createTest(@Validated(value = OnCreate.class) @RequestBody TestRequestDTO request)
			throws NotFoundException, ConflictException {
		log.info("Create test request received");
		TestResponseDTO response = testService.createTest(request);

		return respond(response, "test created with uuid " + response.getUuid());
	}

	@Operation(summary = SwaggerConstants.Tests.UPDATE_SUMMARY, description = SwaggerConstants.Tests.UPDATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Tests.RESPONSE_409, content = @Content)
	@PutMapping
	@PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#request.uuid, authentication)")
	public ResponseEntity<Object> updateTest(@Validated(value = OnUpdate.class) @RequestBody TestRequestDTO request)
			throws NotFoundException, ConflictException {
		log.info("Update test request received for uuid={}", request.getUuid());
		TestResponseDTO response = testService.updateTest(request);

		return respond(response, "test updated successfully");
	}

	@Operation(summary = SwaggerConstants.Tests.GET_ALL_SUMMARY, description = SwaggerConstants.Tests.GET_ALL_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping
	public ResponseEntity<Object> getTest(
			@Parameter(description = SwaggerConstants.Common.PAGE_NO_DESCRIPTION) @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = SwaggerConstants.Common.PAGE_SIZE_DESCRIPTION) @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = SwaggerConstants.Common.SORT_BY_DESCRIPTION) @RequestParam(defaultValue = "name") String sortBy,
			@Parameter(description = SwaggerConstants.Common.SORT_DIR_DESCRIPTION) @RequestParam(defaultValue = "asc") String sortDir) {

		log.debug("Fetch tests request: pageNo={}, pageSize={}", pageNo, pageSize);
		Page<TestSummaryDTO> tests = testService.getAllTest(pageNo, pageSize, sortBy, sortDir);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(tests)
				.setMessage("tests fetched  successfully").setPageNumber(tests.getNumber())
				.setTotalPages(tests.getTotalPages()).setHasPreviousPage(tests.hasPrevious())
				.setHasNextPage(tests.hasNext()).setTotalCount(tests.getTotalElements())
				.setPageSize((long) tests.getSize()).create();
	}

	@Operation(summary = SwaggerConstants.Tests.GET_ONE_SUMMARY, description = SwaggerConstants.Tests.GET_ONE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping("/{uuid}")
	@PreAuthorize("(hasRole('TEACHER') and @testAuthorization.isOwner(#uuid, authentication) or (hasRole('STUDENT') and @testAuthorization.hasAccess(#uuid, authentication)))")
	public ResponseEntity<Object> getTest(@PathVariable UUID uuid) throws NotFoundException {
		log.debug("Fetch test request for uuid={}", uuid);
		TestResponseDTO test = testService.getTest(uuid);

		return respond(test, "test fetched with uuid " + uuid);
	}

	@Operation(summary = SwaggerConstants.Tests.DELETE_SUMMARY, description = SwaggerConstants.Tests.DELETE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@DeleteMapping("/{uuid}")
	@PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> deleteTest(@PathVariable UUID uuid) throws NotFoundException {

		log.info("Delete test request received for uuid={}", uuid);
		testService.deleteTest(uuid);

		return respond(null, "test with uuid " + uuid + " deleted successfully");
	}

	@Operation(summary = SwaggerConstants.Tests.GET_QUESTIONS_SUMMARY, description = SwaggerConstants.Tests.GET_QUESTIONS_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping("/{uuid}/questions")
	@PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> getAllQuestion(@PathVariable UUID uuid,
			@Parameter(description = SwaggerConstants.Common.PAGE_NO_DESCRIPTION) @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = SwaggerConstants.Common.PAGE_SIZE_DESCRIPTION) @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = SwaggerConstants.Common.SORT_BY_DESCRIPTION) @RequestParam(defaultValue = "question") String sortBy,
			@Parameter(description = SwaggerConstants.Common.SORT_DIR_DESCRIPTION) @RequestParam(defaultValue = "asc") String sortDir)
			throws NotFoundException {
		log.debug("Fetch questions request for test uuid={}", uuid);
		Page<QuestionResponseDTO> questions = questionService.getAllQuestionByTestUuid(pageNo, pageSize, sortBy,
				sortDir, uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(questions)
				.setMessage("tests fetched  successfully").setPageNumber(questions.getNumber())
				.setTotalPages(questions.getTotalPages()).setHasPreviousPage(questions.hasPrevious())
				.setHasNextPage(questions.hasNext()).setTotalCount(questions.getTotalElements())
				.setPageSize((long) questions.getSize()).create();
	}

	/**
	 * Private method for response
	 * 
	 * @param data
	 * @param message
	 * @return
	 */
	private ResponseEntity<Object> respond(Object data, String message) {
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(data).setMessage(message)
				.create();
	}

}
