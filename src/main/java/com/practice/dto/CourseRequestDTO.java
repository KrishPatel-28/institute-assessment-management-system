package com.practice.dto;

import java.util.UUID;

import com.practice.validation.ValidationGroups.OnCreate;
import com.practice.validation.ValidationGroups.OnUpdate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.COURSE_REQUEST)
public class CourseRequestDTO {

    @Schema(description = SwaggerConstants.Fields.UPDATE_UUID)
    @NotNull(groups = OnUpdate.class)
    private UUID uuid;

    @Schema(description = SwaggerConstants.Fields.INSTITUTE_UUID)
    @NotNull(groups = OnCreate.class)
    private UUID instituteUuid;

    @Schema(description = SwaggerConstants.Fields.NAME)
    @NotBlank(groups = OnCreate.class)
    @Size(max = 150)
    private String name;

    @Schema(description = SwaggerConstants.Fields.DESCRIPTION)
    @Size(max = 1000)
    @NotBlank(groups = OnCreate.class)
    private String description;
}
