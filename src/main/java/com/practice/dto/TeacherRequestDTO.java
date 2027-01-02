package com.practice.dto;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.TEACHER_REQUEST)
public class TeacherRequestDTO {
    @Schema(description = SwaggerConstants.Fields.NAME)
    private String name;

    @Schema(description = SwaggerConstants.Fields.USER_NAME)
    private String userName;

    @Schema(description = SwaggerConstants.Fields.PASSWORD, accessMode = Schema.AccessMode.WRITE_ONLY)
    private String password;
}
