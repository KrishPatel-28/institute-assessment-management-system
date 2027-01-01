package com.practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.practice.util.SwaggerConstants;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    OpenAPI openAPI() {
	return new OpenAPI().info(new Info().title(SwaggerConstants.API_TITLE)
		.description(SwaggerConstants.API_DESCRIPTION).version(SwaggerConstants.API_VERSION));
    }
}
