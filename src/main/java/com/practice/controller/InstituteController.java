package com.practice.controller;

import java.io.IOException;
import java.security.Principal;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.dto.ImageRequestDTO;
import com.practice.dto.ImageResponseDTO;
import com.practice.dto.InstituteRequestDTO;
import com.practice.dto.InstituteResponseDTO;
import com.practice.entity.UserPrincipal;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.exception.ValidationException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.ImageService;
import com.practice.service.InstituteService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/institutes")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = SwaggerConstants.Institutes.TAG_NAME, description = SwaggerConstants.Institutes.DESCRIPTION)
public class InstituteController {
	private final InstituteService instituteService;
	private final ImageService imageService;

	@Operation(summary = SwaggerConstants.Institutes.CREATE_SUMMARY, description = SwaggerConstants.Institutes.CREATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Institutes.RESPONSE_409, content = @Content)
	@PostMapping
	public ResponseEntity<Object> createInstitute(
			@Validated(value = OnCreate.class) @RequestBody InstituteRequestDTO request, Authentication authentication)
			throws ConflictException {

		log.info("Create institute request received");
		UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

		Long userId = userPrincipal.getId();

		InstituteResponseDTO response = instituteService.createInstitute(userId, request);

		return respond(response, "institute created with uuid " + response.getUuid());
	}

	@Operation(summary = SwaggerConstants.Institutes.UPDATE_SUMMARY, description = SwaggerConstants.Institutes.UPDATE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_409, description = SwaggerConstants.Institutes.RESPONSE_409, content = @Content)
	@PutMapping
	@PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#request.uuid, authentication)")
	public ResponseEntity<Object> updateInstitute(
			@Validated(value = OnUpdate.class) @RequestBody InstituteRequestDTO request)
			throws NotFoundException, ConflictException {
		log.info("Update institute request received for uuid={}", request.getUuid());
		InstituteResponseDTO response = instituteService.updateInstitute(request);

		return respond(response, "institute updated successfully");
	}

	@Operation(summary = SwaggerConstants.Institutes.GET_ALL_SUMMARY, description = SwaggerConstants.Institutes.GET_ALL_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping
	public ResponseEntity<Object> getInstitute(
			@Parameter(description = SwaggerConstants.Common.PAGE_NO_DESCRIPTION) @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = SwaggerConstants.Common.PAGE_SIZE_DESCRIPTION) @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = SwaggerConstants.Common.SORT_BY_DESCRIPTION) @RequestParam(defaultValue = "name") String sortBy,
			@Parameter(description = SwaggerConstants.Common.SORT_DIR_DESCRIPTION) @RequestParam(defaultValue = "asc") String sortDir) {

		log.debug("Fetch institutes request: pageNo={}, pageSize={}", pageNo, pageSize);
		Page<InstituteResponseDTO> institutes = instituteService.getAllInstitute(pageNo, pageSize, sortBy, sortDir);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(institutes)
				.setMessage("institutes fetched successfully").setPageNumber(institutes.getNumber())
				.setTotalPages(institutes.getTotalPages()).setHasPreviousPage(institutes.hasPrevious())
				.setHasNextPage(institutes.hasNext()).setTotalCount(institutes.getTotalElements())
				.setPageSize((long) institutes.getSize()).create();
	}

	@Operation(summary = SwaggerConstants.Institutes.GET_ONE_SUMMARY, description = SwaggerConstants.Institutes.GET_ONE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping("/{uuid}")
	@PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> getInstitute(@PathVariable UUID uuid, Principal principal) throws NotFoundException {

		log.info("User trying to fetch:{} role:{}", principal.getName(),
				SecurityContextHolder.getContext().getAuthentication().getAuthorities());

		InstituteResponseDTO institute = instituteService.getInstitute(uuid);

		return respond(institute, "institute fetched with uuid " + uuid);
	}

	@Operation(summary = SwaggerConstants.Institutes.DELETE_SUMMARY, description = SwaggerConstants.Institutes.DELETE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@DeleteMapping("/{uuid}")
	@PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> deleteInstitute(@PathVariable UUID uuid) throws NotFoundException {

		log.info("Delete institute request received for uuid={}", uuid);
		instituteService.deleteInstitute(uuid);

		return respond(null, "institute with uuid " + uuid + " deleted successfully");
	}

	@Operation(summary = SwaggerConstants.Institutes.UPLOAD_IMAGE_SUMMARY, description = SwaggerConstants.Institutes.UPLOAD_IMAGE_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_400, description = SwaggerConstants.RESPONSE_400, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@PostMapping(value = "/{uuid}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#request.uuid, authentication)")
	public ResponseEntity<Object> uploadImage(@Valid @ModelAttribute ImageRequestDTO request)
			throws NotFoundException, IOException, ValidationException {
		log.info("Image upload request for institute uuid={}", request.getUuid());
		ImageResponseDTO uploadImage = imageService.uploadImage(request);

		return respond(uploadImage, "image upload successfully");
	}

	@Operation(summary = SwaggerConstants.Institutes.GET_IMAGES_SUMMARY, description = SwaggerConstants.Institutes.GET_IMAGES_DESCRIPTION)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_200, description = SwaggerConstants.RESPONSE_200)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_401, description = SwaggerConstants.RESPONSE_401, content = @Content)
	@ApiResponse(responseCode = SwaggerConstants.RESPONSE_CODE_403, description = SwaggerConstants.RESPONSE_403, content = @Content)
	@GetMapping("/{uuid}/images/fetch")
	@PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#uuid, authentication)")
	public ResponseEntity<Object> getImages(
			@Parameter(description = SwaggerConstants.Common.PAGE_NO_DESCRIPTION) @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = SwaggerConstants.Common.PAGE_SIZE_DESCRIPTION) @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = SwaggerConstants.Common.SORT_BY_DESCRIPTION) @RequestParam(defaultValue = "createdAt") String sortBy,
			@Parameter(description = SwaggerConstants.Common.SORT_DIR_DESCRIPTION) @RequestParam(defaultValue = "asc") String sortDir,
			@PathVariable UUID uuid) throws NotFoundException {
		log.debug("Fetch images request for institute uuid={}", uuid);
		Page<ImageResponseDTO> images = imageService.getImages(uuid, pageNo, pageSize, sortBy, sortDir);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(images)
				.setMessage("institutes fetched  successfully").setPageNumber(images.getNumber())
				.setTotalPages(images.getTotalPages()).setHasPreviousPage(images.hasPrevious())
				.setHasNextPage(images.hasNext()).setTotalCount(images.getTotalElements())
				.setPageSize((long) images.getSize()).create();
	}

	private ResponseEntity<Object> respond(Object data, String message) {
		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(data).setMessage(message)
				.create();
	}
}
