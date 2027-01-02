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
@Schema(description = SwaggerConstants.Schemas.INSTITUTE_REQUEST)
public class InstituteRequestDTO {

	@Schema(description = SwaggerConstants.Fields.UPDATE_UUID)
	@NotNull(groups = OnUpdate.class, message = "uuid is compulsory for update")
	private UUID uuid;

	@Schema(description = SwaggerConstants.Fields.NAME)
	@NotBlank(groups = OnCreate.class, message = "name can't be blank")
	@Size(max = 150, message = "size must be less than 150 characters")
	private String name;

	@Schema(description = SwaggerConstants.Fields.ADDRESS)
	@NotBlank(groups = OnCreate.class, message = "address can't be blank")
	@Size(max = 250, message = "size must be less than 250 characters")
	private String address;
}
