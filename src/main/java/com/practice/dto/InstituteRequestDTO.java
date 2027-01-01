package com.practice.dto;

import java.util.UUID;

import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class InstituteRequestDTO {

    @NotNull(groups = OnUpdate.class, message = "uuid is compulsory for update")
    private UUID uuid;

    @NotBlank(groups = OnCreate.class, message = "name can't be blank")
    @Size(max = 150, message = "size must be less than 150 characters")
    private String name;

    @NotBlank(groups = OnCreate.class, message = "address can't be blank")
    @Size(max = 250, message = "size must be less than 250 characters")
    private String address;
}
