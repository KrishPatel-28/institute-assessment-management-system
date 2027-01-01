package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class TestSummaryDTO {
    private UUID uuid;

    private String name;

    private String courseName;
}
