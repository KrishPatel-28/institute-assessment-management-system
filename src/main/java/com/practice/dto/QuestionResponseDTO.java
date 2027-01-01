package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class QuestionResponseDTO {

    private UUID uuid;

    private String question;

    private TestSummaryDTO test;

}