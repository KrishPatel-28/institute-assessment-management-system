package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class InstituteResponseDTO {

    private UUID uuid;

    private String name;

    private String address;
}
