package com.practice.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class StudentResponseDTO {

    private UUID uuid;

    private String name;

    private UserResponseDTO user;

}
