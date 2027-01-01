package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class UserResponseDTO {
    private String userName;
    private UUID uuid;
    private String token;
}
