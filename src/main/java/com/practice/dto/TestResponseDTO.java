package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class TestResponseDTO {

    private UUID uuid;

    private String name;

    private CourseSummaryDTO course;
}
