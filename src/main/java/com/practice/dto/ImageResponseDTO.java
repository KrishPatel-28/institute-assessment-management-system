package com.practice.dto;

import java.util.UUID;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.IMAGE_RESPONSE)
public class ImageResponseDTO {

    @Schema(description = SwaggerConstants.Fields.UUID)
    private UUID uuid;

    @Schema(description = SwaggerConstants.Fields.ORIGINAL_NAME)
    private String originalName;

    @Schema(description = SwaggerConstants.Fields.CONTENT_TYPE)
    private String contentType;

    @Schema(description = SwaggerConstants.Fields.INSTITUTE)
    private InstituteResponseDTO institute;
}
