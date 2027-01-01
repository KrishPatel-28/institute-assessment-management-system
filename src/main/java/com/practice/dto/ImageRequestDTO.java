package com.practice.dto;

import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ImageRequestDTO {

    @NotNull
    private UUID uuid;

    @NotNull
    private MultipartFile file;
}
