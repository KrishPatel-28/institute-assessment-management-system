package com.practice.dto;

import java.util.UUID;

import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class QuestionRequestDTO {

    @NotNull(groups = OnUpdate.class)
    private UUID uuid;

    @NotBlank(groups = OnCreate.class)
    @Size(max = 255)
    private String question;

    @NotNull(groups = OnCreate.class)
    private UUID testUuid;

}
