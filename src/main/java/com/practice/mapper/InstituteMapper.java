package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.InstituteRequestDTO;
import com.practice.dto.InstituteResponseDTO;
import com.practice.entity.Institutes;

@Configuration
public class InstituteMapper {
    public Institutes toEntity(InstituteRequestDTO request) {
	Institutes institute = new Institutes();
	BeanUtils.copyProperties(request, institute);
	return institute;
    }

    public InstituteResponseDTO toResponse(Institutes institute) {
	InstituteResponseDTO response = new InstituteResponseDTO();
	BeanUtils.copyProperties(institute, response);
	return response;
    }
}
