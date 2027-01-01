package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.ImageResponseDTO;
import com.practice.dto.InstituteResponseDTO;
import com.practice.entity.Images;

@Configuration
public class ImageMapper {
    public ImageResponseDTO toResponse(Images image) {
	ImageResponseDTO response = new ImageResponseDTO();
	BeanUtils.copyProperties(image, response);

	response.setInstitute(new InstituteResponseDTO());
	BeanUtils.copyProperties(image.getInstitute(), response.getInstitute());

	return response;
    }
}
