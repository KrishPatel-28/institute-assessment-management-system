package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class ImageResponseDTO {

    private UUID uuid;

    private String originalName;

    private String contentType;

    private InstituteResponseDTO institute;
}
