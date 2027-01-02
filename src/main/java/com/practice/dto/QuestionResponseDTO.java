package com.practice.dto;

import java.util.UUID;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.QUESTION_RESPONSE)
public class QuestionResponseDTO {

    @Schema(description = SwaggerConstants.Fields.UUID)
    private UUID uuid;

    @Schema(description = SwaggerConstants.Fields.QUESTION)
    private String question;

    @Schema(description = SwaggerConstants.Fields.TEST)
    private TestSummaryDTO test;

}