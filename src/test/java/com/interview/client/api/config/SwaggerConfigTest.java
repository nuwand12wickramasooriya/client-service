package com.interview.client.api.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

class SwaggerConfigTest {

    @Test
    void createsClientManagementOpenApiMetadata() {
        OpenAPI openAPI = new SwaggerConfig().clientApiOpenAPI();

        assertEquals("Client Management API", openAPI.getInfo().getTitle());
        assertEquals("v1", openAPI.getInfo().getVersion());
    }
}
