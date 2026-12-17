package com.hcl.assignment6.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI studentApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Assignment 6 — Student Records REST API")
                        .description("Spring Boot REST API with Bean Validation, @RestControllerAdvice, and OpenAPI")
                        .version("1.0.0"));
    }
}
