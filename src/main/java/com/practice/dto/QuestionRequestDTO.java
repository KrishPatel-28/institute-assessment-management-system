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
@Schema(description = SwaggerConstants.Schemas.QUESTION_REQUEST)
public class QuestionRequestDTO {

    @Schema(description = SwaggerConstants.Fields.UPDATE_UUID)
    @NotNull(groups = OnUpdate.class)
    private UUID uuid;

    @Schema(description = SwaggerConstants.Fields.QUESTION)
    @NotBlank(groups = OnCreate.class)
    @Size(max = 255)
    private String question;

    @Schema(description = SwaggerConstants.Fields.TEST_UUID)
    @NotNull(groups = OnCreate.class)
    private UUID testUuid;

}
