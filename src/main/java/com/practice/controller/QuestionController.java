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

import com.practice.dto.QuestionRequestDTO;
import com.practice.dto.QuestionResponseDTO;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.QuestionService;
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
@RequestMapping("api/question")
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = SwaggerConstants.Questions.TAG_NAME, description = SwaggerConstants.Questions.DESCRIPTION)
@Slf4j
public class QuestionController {
	private final QuestionService questionService;

	@Operation(summary = SwaggerConstants.Questions.CREATE_SUMMARY, description = SwaggerConstants.Questions.CREATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Questions.RESPONSE_409, content = @Content)
	@PostMapping
	@PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#request.testUuid,authentication)")
	public ResponseEntity<Object> createQuestion(
			@Validated(value = OnCreate.class) @RequestBody QuestionRequestDTO request)
			throws NotFoundException, ConflictException {
		log.info("Create question request received");
		QuestionResponseDTO response = questionService.createQuestion(request);

		return respond(response, "question created with uuid " + response.getUuid());
	}

	@Operation(summary = SwaggerConstants.Questions.UPDATE_SUMMARY, description = SwaggerConstants.Questions.UPDATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Questions.RESPONSE_409, content = @Content)
	@PutMapping
	@PreAuthorize("hasRole('TEACHER') and @questionAuthorization.isOwner(#request.uuid, authentication)")
	public ResponseEntity<Object> updateQuestion(
			@Validated(value = OnUpdate.class) @RequestBody QuestionRequestDTO request)
			throws NotFoundException, ConflictException {
		log.info("Update question request received for uuid={}", request.getUuid());
		QuestionResponseDTO response = questionService.updateQuestion(request);

		return respond(response, "question updated successfully");
	}

	@Operation(summary = SwaggerConstants.Questions.GET_ALL_SUMMARY, description = SwaggerConstants.Questions.GET_ALL_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping
	public ResponseEntity<Object> getQuestion(
			@Parameter(description = SwaggerConstants.Common.PAGE_NO_DESCRIPTION) @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = SwaggerConstants.Common.PAGE_SIZE_DESCRIPTION) @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = SwaggerConstants.Common.SORT_BY_DESCRIPTION) @RequestParam(defaultValue = "question") String sortBy,
			@Parameter(description = SwaggerConstants.Common.SORT_DIR_DESCRIPTION) @RequestParam(defaultValue = "asc") String sortDir) {

		log.debug("Fetch questions request: pageNo={}, pageSize={}", pageNo, pageSize);
		Page<QuestionResponseDTO> questions = questionService.getAllQuestion(pageNo, pageSize, sortBy, sortDir);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(questions)
				.setMessage("questions fetched  successfully").setPageNumber(questions.getNumber())
				.setTotalPages(questions.getTotalPages()).setHasPreviousPage(questions.hasPrevious())
				.setHasNextPage(questions.hasNext()).setTotalCount(questions.getTotalElements())
				.setPageSize((long) questions.getSize()).create();
	}

	@Operation(summary = SwaggerConstants.Questions.GET_ONE_SUMMARY, description = SwaggerConstants.Questions.GET_ONE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping("/{uuid}")
	@PreAuthorize("(hasRole('TEACHER') and @questionAuthorization.isOwner(#uuid, authentication)) or (hasRole('STUDENT') and @questionAuthorization.hasAccess(#uuid,authorization))")
	public ResponseEntity<Object> getQuestion(@PathVariable UUID uuid) throws NotFoundException {
		log.debug("Fetch question request for uuid={}", uuid);
		QuestionResponseDTO question = questionService.getQuestion(uuid);

		return respond(question, "question fetched with uuid " + uuid);
	}

	@Operation(summary = SwaggerConstants.Questions.DELETE_SUMMARY, description = SwaggerConstants.Questions.DELETE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@DeleteMapping("/{uuid}")
	@PreAuthorize("hasRole('TEACHER') and @questionAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> deleteQuestion(@PathVariable UUID uuid) throws NotFoundException {

		log.info("Delete question request received for uuid={}", uuid);
		questionService.deleteQuestion(uuid);

		return respond(null, "question with uuid " + uuid + " deleted successfully");
	}

	private ResponseEntity<Object> respond(Object data, String message) {
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(data).setMessage(message)
				.create();
	}
}
