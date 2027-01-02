package com.practice.dto;

import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.IMAGE_REQUEST)
public class ImageRequestDTO {

    @Schema(description = SwaggerConstants.Fields.UUID)
    @NotNull
    private UUID uuid;

    @Schema(description = SwaggerConstants.Fields.FILE)
    @NotNull
    private MultipartFile file;
}
