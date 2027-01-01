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
import com.practice.exception.NotFoundException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.QuestionService;
import com.practice.service.TestService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/tests")
@RequiredArgsConstructor
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = SwaggerConstants.Tests.TAG_NAME, description = SwaggerConstants.Tests.DESCRIPTION)
public class TestController {
    private final TestService testService;
    private final QuestionService questionService;

    @PostMapping
    @PreAuthorize("hasRole('TEACHER') and @courseAuthorization.isOwner(#request.courseUuid,authentication)")
    public ResponseEntity<Object> createTest(@Validated(value = OnCreate.class) @RequestBody TestRequestDTO request)
	    throws NotFoundException {
	TestResponseDTO response = testService.createTest(request);

	return respond(response, "test created with uuid " + response.getUuid());
    }

    @PutMapping
    @PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#request.uuid, authentication)")
    public ResponseEntity<Object> updateTest(@Validated(value = OnUpdate.class) @RequestBody TestRequestDTO request)
	    throws NotFoundException {
	TestResponseDTO response = testService.updateTest(request);

	return respond(response, "test updated successfully");
    }

    @GetMapping
    public ResponseEntity<Object> getTest(@RequestParam(defaultValue = "0") int pageNo,
	    @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "name") String sortBy,
	    @RequestParam(defaultValue = "asc") String sortDir) {

	Page<TestSummaryDTO> tests = testService.getAllTest(pageNo, pageSize, sortBy, sortDir);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(tests)
		.setMessage("tests fetched  successfully").setPageNumber(tests.getNumber())
		.setTotalPages(tests.getTotalPages()).setHasPreviousPage(tests.hasPrevious())
		.setHasNextPage(tests.hasNext()).setTotalCount(tests.getTotalElements())
		.setPageSize((long) tests.getSize()).create();
    }

    @GetMapping("/{uuid}")
    @PreAuthorize("(hasRole('TEACHER') and @testAuthorization.isOwner(#uuid, authentication) or (hasRole('STUDENT') and @testAuthorization.hasAccess(#uuid, authentication)))")
    public ResponseEntity<Object> getTest(@PathVariable UUID uuid) throws NotFoundException {
	TestResponseDTO test = testService.getTest(uuid);

	return respond(test, "test fetched with uuid " + uuid);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> deleteTest(@PathVariable UUID uuid) throws NotFoundException {

	testService.deleteTest(uuid);

	return respond(null, "test with uuid " + uuid + " deleted successfully");
    }

    @GetMapping("/{uuid}/questions")
    @PreAuthorize("hasRole('TEACHER') and @testAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> getAllQuestion(@PathVariable UUID uuid, @RequestParam(defaultValue = "0") int pageNo,
	    @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "question") String sortBy,
	    @RequestParam(defaultValue = "asc") String sortDir) throws NotFoundException {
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
