package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class TeacherResponseDTO {
    private UUID uuid;

    private String name;

    private UserResponseDTO user;
}
