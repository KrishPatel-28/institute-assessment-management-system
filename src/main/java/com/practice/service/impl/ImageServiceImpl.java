package com.practice.service.impl;

import java.io.IOException;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.practice.dto.ImageRequestDTO;
import com.practice.dto.ImageResponseDTO;
import com.practice.entity.Images;
import com.practice.entity.Institutes;
import com.practice.exception.NotFoundException;
import com.practice.exception.ValidationException;
import com.practice.mapper.ImageMapper;
import com.practice.repository.ImagesRepository;
import com.practice.service.FileStorageService;
import com.practice.service.ImageService;
import com.practice.service.InstituteService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ImageServiceImpl implements ImageService {
    private final InstituteService instituteService;
    private final FileStorageService fileStorageService;
    private final ImageMapper imageMapper;

    private final ImagesRepository imagesRepository;

    @Override
    public ImageResponseDTO uploadImage(ImageRequestDTO request)
	    throws NotFoundException, IOException, ValidationException {

	Institutes institute = instituteService.getInstituteEntity(request.getUuid());

	// Storing before creating an entity
	String storeFile = fileStorageService.storeFile(request.getFile());
	log.info("Image stored for institute uuid={}: {}", request.getUuid(), storeFile);

	Images image = new Images();
	image.setInstitute(institute);
	image.setOriginalName(storeFile);
	image.setStoredName(storeFile);
	image.setContentType(request.getFile().getContentType());

	return imageMapper.toResponse(imagesRepository.save(image));
    }

    @Override
    public Page<ImageResponseDTO> getImages(UUID uuid, int pageNo, int pageSize, String sortBy, String sortDir)
	    throws NotFoundException {
	if (!instituteService.existsByUuid(uuid)) {
	    throw new NotFoundException("No instructor of uuid " + uuid);
	}

	Sort sort = sortBy.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).descending();
	Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

	Page<Images> images = imagesRepository.findAllByIsActiveTrueAndInstitute_Uuid(uuid, pageable);

	return images.map(imageMapper::toResponse);
    }

}
