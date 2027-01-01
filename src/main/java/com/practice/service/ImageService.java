package com.practice.service;

import java.io.IOException;
import java.util.UUID;

import org.springframework.data.domain.Page;

import com.practice.dto.ImageRequestDTO;
import com.practice.dto.ImageResponseDTO;
import com.practice.exception.NotFoundException;
import com.practice.exception.ValidationException;

public interface ImageService {
    ImageResponseDTO uploadImage(ImageRequestDTO request) throws NotFoundException, IOException, ValidationException;

    Page<ImageResponseDTO> getImages(UUID uuid, int pageNo, int pageSize, String sortBy, String sortDir)
	    throws NotFoundException;
}
