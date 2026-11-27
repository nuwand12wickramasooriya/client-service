package com.interview.client.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI clientApiOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Client Management API")
                        .version("v1")
                        .description("REST API for managing clients and retrieving external users."));
    }
}
