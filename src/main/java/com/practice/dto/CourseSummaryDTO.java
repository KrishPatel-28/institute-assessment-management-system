package com.practice.dto;

import java.util.UUID;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.practice.util.SwaggerConstants;

@Data
@Schema(description = SwaggerConstants.Schemas.COURSE_SUMMARY)
public class CourseSummaryDTO {

    @Schema(description = SwaggerConstants.Fields.UUID)
    private UUID uuid;

    @Schema(description = SwaggerConstants.Fields.NAME)
    private String name;

    @Schema(description = SwaggerConstants.Fields.DESCRIPTION)
    private String description;

    @Schema(description = SwaggerConstants.Fields.INSTITUTE_NAME)
    private String instituteName;

}
