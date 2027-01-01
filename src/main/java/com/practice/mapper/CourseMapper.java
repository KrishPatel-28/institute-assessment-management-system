package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.CourseRequestDTO;
import com.practice.dto.CourseResponseDTO;
import com.practice.dto.CourseSummaryDTO;
import com.practice.dto.InstituteResponseDTO;
import com.practice.entity.Courses;

@Configuration
public class CourseMapper {

    public Courses toEntity(CourseRequestDTO request) {
	Courses course = new Courses();
	BeanUtils.copyProperties(request, course);
	return course;
    }

    public CourseResponseDTO toResponse(Courses course) {
	CourseResponseDTO response = new CourseResponseDTO();
	response.setInstitute(new InstituteResponseDTO());

	BeanUtils.copyProperties(course, response);
	BeanUtils.copyProperties(course.getInstitute(), response.getInstitute());

	return response;
    }

    public CourseSummaryDTO toSummary(Courses course) {
	CourseSummaryDTO response = new CourseSummaryDTO();

	BeanUtils.copyProperties(course, response);

	response.setInstituteName(course.getInstitute().getName());

	return response;
    }
}
