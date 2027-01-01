package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.CourseSummaryDTO;
import com.practice.dto.TestRequestDTO;
import com.practice.dto.TestResponseDTO;
import com.practice.dto.TestSummaryDTO;
import com.practice.entity.Tests;

@Configuration
public class TestMapper {
    public Tests toEntity(TestRequestDTO request) {
	Tests test = new Tests();
	BeanUtils.copyProperties(request, test);
	return test;
    }

    public TestResponseDTO toResponse(Tests test) {
	TestResponseDTO response = new TestResponseDTO();
	BeanUtils.copyProperties(test, response);

	response.setCourse(new CourseSummaryDTO());
	BeanUtils.copyProperties(test.getCourse(), response.getCourse());

	response.getCourse().setInstituteName(test.getCourse().getInstitute().getName());

	return response;
    }

    public TestSummaryDTO toSummary(Tests test) {

	TestSummaryDTO summary = new TestSummaryDTO();
	BeanUtils.copyProperties(test, summary);

	summary.setCourseName(test.getCourse().getName());

	return summary;

    }
}
