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
import com.practice.exception.NotFoundException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.QuestionService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/question")
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = SwaggerConstants.Questions.TAG_NAME, description = SwaggerConstants.Questions.DESCRIPTION)
public class QuestionController {
    private final QuestionService questionService;

    @PostMapping
    @PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#request.testUuid,authentication)")
    public ResponseEntity<Object> createQuestion(
	    @Validated(value = OnCreate.class) @RequestBody QuestionRequestDTO request) throws NotFoundException {
	QuestionResponseDTO response = questionService.createQuestion(request);

	return respond(response, "question created with uuid " + response.getUuid());
    }

    @PutMapping
    @PreAuthorize("hasRole('TEACHER') and @questionAuthorization.isOwner(#request.uuid, authentication)")
    public ResponseEntity<Object> updateQuestion(
	    @Validated(value = OnUpdate.class) @RequestBody QuestionRequestDTO request) throws NotFoundException {
	QuestionResponseDTO response = questionService.updateQuestion(request);

	return respond(response, "question updated successfully");
    }

    @GetMapping
    public ResponseEntity<Object> getQuestion(@RequestParam(defaultValue = "0") int pageNo,
	    @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "question") String sortBy,
	    @RequestParam(defaultValue = "asc") String sortDir) {

	Page<QuestionResponseDTO> questions = questionService.getAllQuestion(pageNo, pageSize, sortBy, sortDir);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(questions)
		.setMessage("questions fetched  successfully").setPageNumber(questions.getNumber())
		.setTotalPages(questions.getTotalPages()).setHasPreviousPage(questions.hasPrevious())
		.setHasNextPage(questions.hasNext()).setTotalCount(questions.getTotalElements())
		.setPageSize((long) questions.getSize()).create();
    }

    @GetMapping("/{uuid}")
    @PreAuthorize("(hasRole('TEACHER') and @questionAuthorization.isOwner(#uuid, authentication)) or (hasRole('STUDENT') and @questionAuthorization.hasAccess(#uuid,authorization))")
    public ResponseEntity<Object> getQuestion(@PathVariable UUID uuid) throws NotFoundException {
	QuestionResponseDTO question = questionService.getQuestion(uuid);

	return respond(question, "question fetched with uuid " + uuid);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize("hasRole('TEACHER') and @questionAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> deleteQuestion(@PathVariable UUID uuid) throws NotFoundException {

	questionService.deleteQuestion(uuid);

	return respond(null, "question with uuid " + uuid + " deleted successfully");
    }

    private ResponseEntity<Object> respond(Object data, String message) {
	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(data).setMessage(message)
		.create();
    }
}
