package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class CourseResponseDTO {

    private UUID uuid;

    private String name;

    private String description;

    private InstituteResponseDTO institute;
}
