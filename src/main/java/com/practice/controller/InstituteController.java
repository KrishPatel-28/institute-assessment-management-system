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
import com.practice.exception.NotFoundException;
import com.practice.exception.ValidationException;
import com.practice.responseHandler.GenericResponseHandlers;
import com.practice.service.ImageService;
import com.practice.service.InstituteService;
import com.practice.util.SwaggerConstants;
import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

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

    @PostMapping
    public ResponseEntity<Object> createInstitute(
	    @Validated(value = OnCreate.class) @RequestBody InstituteRequestDTO request,
	    Authentication authentication) {

	UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

	Long userId = userPrincipal.getId();

	InstituteResponseDTO response = instituteService.createInstitute(userId, request);

	return respond(response, "institute created with uuid " + response.getUuid());
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#request.uuid, authentication)")
    public ResponseEntity<Object> updateInstitute(
	    @Validated(value = OnUpdate.class) @RequestBody InstituteRequestDTO request) throws NotFoundException {
	InstituteResponseDTO response = instituteService.updateInstitute(request);

	return respond(response, "institute updated successfully");
    }

    @GetMapping
    public ResponseEntity<Object> getInstitute(@RequestParam(defaultValue = "0") int pageNo,
	    @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "name") String sortBy,
	    @RequestParam(defaultValue = "asc") String sortDir) {

	Page<InstituteResponseDTO> institutes = instituteService.getAllInstitute(pageNo, pageSize, sortBy, sortDir);

	return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setPage(institutes)
		.setMessage("institutes fetched  successfully").setPageNumber(institutes.getNumber())
		.setTotalPages(institutes.getTotalPages()).setHasPreviousPage(institutes.hasPrevious())
		.setHasNextPage(institutes.hasNext()).setTotalCount(institutes.getTotalElements())
		.setPageSize((long) institutes.getSize()).create();
    }

    @GetMapping("/{uuid}")
    @PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> getInstitute(@PathVariable UUID uuid, Principal principal) throws NotFoundException {

	log.info("User trying to fetch:{} role:{}", principal.getName(),
		SecurityContextHolder.getContext().getAuthentication().getAuthorities());

	InstituteResponseDTO institute = instituteService.getInstitute(uuid);

	return respond(institute, "institute fetched with uuid " + uuid);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> deleteInstitute(@PathVariable UUID uuid) throws NotFoundException {

	instituteService.deleteInstitute(uuid);

	return respond(null, "institute with uuid " + uuid + " deleted successfully");
    }

    @PostMapping(value = "/{uuid}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#request.uuid, authentication)")
    public ResponseEntity<Object> uploadImage(@Valid @ModelAttribute ImageRequestDTO request)
	    throws NotFoundException, IOException, ValidationException {
	ImageResponseDTO uploadImage = imageService.uploadImage(request);

	return respond(uploadImage, "image upload successfully");
    }

    @GetMapping("/{uuid}/images/fetch")
    @PreAuthorize("hasRole('ADMIN') and @instituteAuthorization.isOwner(#uuid, authentication)")
    public ResponseEntity<Object> getImages(@RequestParam(defaultValue = "0") int pageNo,
	    @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "createdAt") String sortBy,
	    @RequestParam(defaultValue = "asc") String sortDir, @PathVariable UUID uuid) throws NotFoundException {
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
