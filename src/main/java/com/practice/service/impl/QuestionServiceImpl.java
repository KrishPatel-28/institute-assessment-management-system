package com.practice.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.practice.dto.QuestionRequestDTO;
import com.practice.dto.QuestionResponseDTO;
import com.practice.entity.Questions;
import com.practice.entity.Tests;
import com.practice.exception.ConflictException;
import com.practice.exception.NotFoundException;
import com.practice.mapper.QuestionMapper;
import com.practice.repository.QuestionRepository;
import com.practice.service.QuestionService;
import com.practice.service.TestService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionServiceImpl implements QuestionService {
	private final QuestionRepository questionRepository;
	private final TestService testService;
	private final QuestionMapper questionMapper;

	@Override
	public QuestionResponseDTO createQuestion(QuestionRequestDTO request) throws NotFoundException, ConflictException {

		Tests test = testService.getTestEntity(request.getTestUuid());

		request.setQuestion(request.getQuestion().trim());
		validateQuestion(request.getQuestion(), request.getTestUuid());

		Questions question = questionMapper.toEntity(request);
		question.setTest(test);

		Questions saved = questionRepository.save(question);
		log.info("Question created with uuid={}", saved.getUuid());

		return questionMapper.toResponse(saved);
	}

	@Override
	public QuestionResponseDTO updateQuestion(QuestionRequestDTO request) throws NotFoundException, ConflictException {

		Questions question = getQuestionEntity(request.getUuid());

		request.setQuestion(request.getQuestion().trim());
		validateQuestion(request.getQuestion(), request.getTestUuid());

		if (request.getQuestion() != null && !request.getQuestion().isBlank()) {
			question.setQuestion(request.getQuestion());
		}

		log.info("Question updated with uuid={}", request.getUuid());
		return questionMapper.toResponse(question);
	}

	@Override
	public Questions getQuestionEntity(UUID uuid) throws NotFoundException {
		Questions question = questionRepository.findByUuidAndIsActiveTrue(uuid)
				.orElseThrow(() -> new NotFoundException("No question found with uuid " + uuid));

		return question;
	}

	@Override
	public QuestionResponseDTO getQuestion(UUID uuid) throws NotFoundException {
		return questionMapper.toResponse(getQuestionEntity(uuid));
	}

	@Override
	public Page<QuestionResponseDTO> getAllQuestion(int pageNo, int pageSize, String sortBy, String sortDir) {
		// TODO Auto-generated method stub

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		Page<Questions> questions = questionRepository.findAllByIsActiveTrue(pageable);

		return questions.map(questionMapper::toResponse);
	}

	@Override
	public void deleteQuestion(UUID uuid) throws NotFoundException {
		getQuestionEntity(uuid).setIsActive(false);
		log.info("Question soft deleted with uuid={}", uuid);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return questionRepository.existsByUuidAndIsActiveTrue(uuid);
	}

	@Override
	public Page<QuestionResponseDTO> getAllQuestionByTestUuid(int pageNo, int pageSize, String sortBy, String sortDir,
			UUID testUuid) throws NotFoundException {

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		Page<Questions> questions = questionRepository.findAllByIsActiveTrueAndTestUuid(testUuid, pageable);

		return questions.map(questionMapper::toResponse);
	}

	@Override
	public void validateQuestion(String name, UUID testUuid) throws ConflictException {
		if (questionRepository.existsByQuestionIgnoreCaseAndTest_UuidAndIsActiveTrue(name, testUuid)) {
			log.warn("question {} already exists in same teat having uuid {}", name, testUuid);
			throw new ConflictException("question already exists in same test");
		}
	}
}
