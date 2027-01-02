package com.practice.dto;

import java.util.UUID;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.USER_RESPONSE)
public class UserResponseDTO {
    @Schema(description = SwaggerConstants.Fields.USER_NAME)
    private String userName;
    @Schema(description = SwaggerConstants.Fields.UUID)
    private UUID uuid;
    @Schema(description = SwaggerConstants.Fields.TOKEN, accessMode = Schema.AccessMode.READ_ONLY)
    private String token;
}
