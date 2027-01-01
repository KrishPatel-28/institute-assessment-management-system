package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class CourseSummaryDTO {

    private UUID uuid;

    private String name;

    private String description;

    private String instituteName;

}
