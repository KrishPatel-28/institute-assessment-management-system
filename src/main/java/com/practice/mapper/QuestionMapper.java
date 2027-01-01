package com.practice.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Configuration;

import com.practice.dto.QuestionRequestDTO;
import com.practice.dto.QuestionResponseDTO;
import com.practice.dto.TestSummaryDTO;
import com.practice.entity.Questions;

@Configuration
public class QuestionMapper {
    public Questions toEntity(QuestionRequestDTO request) {
	Questions question = new Questions();
	BeanUtils.copyProperties(request, question);
	return question;
    }

    public QuestionResponseDTO toResponse(Questions question) {
	QuestionResponseDTO response = new QuestionResponseDTO();
	BeanUtils.copyProperties(question, response);

	response.setTest(new TestSummaryDTO());
	BeanUtils.copyProperties(question.getTest(), response.getTest());

	response.getTest().setCourseName(question.getTest().getCourse().getName());

	return response;
    }
}
