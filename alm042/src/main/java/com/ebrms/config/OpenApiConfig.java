package com.ebrms.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI metadata for the EBRMS REST API.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ebrmsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("EBRMS API")
                        .description("Electric Bicycle Rental Management System REST API")
                        .version("v1"));
    }
}
