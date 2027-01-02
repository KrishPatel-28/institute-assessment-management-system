package com.practice.service;

import java.util.UUID;

import org.springframework.data.domain.Page;

import com.practice.dto.QuestionRequestDTO;
import com.practice.dto.QuestionResponseDTO;
import com.practice.entity.Questions;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;

public interface QuestionService {
	QuestionResponseDTO createQuestion(QuestionRequestDTO request) throws NotFoundException, ConflictException;

	QuestionResponseDTO updateQuestion(QuestionRequestDTO request) throws NotFoundException, ConflictException;

	Questions getQuestionEntity(UUID uuid) throws NotFoundException;

	QuestionResponseDTO getQuestion(UUID uuid) throws NotFoundException;

	Page<QuestionResponseDTO> getAllQuestion(int pageNo, int pageSize, String sortBy, String sortDir);

	void deleteQuestion(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);

	Page<QuestionResponseDTO> getAllQuestionByTestUuid(int pageNo, int pageSize, String sortBy, String sortDir,
			UUID uuid) throws NotFoundException;

	void validateQuestion(String name, UUID testUuid) throws ConflictException;
}
