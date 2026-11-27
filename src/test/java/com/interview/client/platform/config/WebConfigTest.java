package com.interview.client.platform.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.interview.client.api.ApiPaths;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

class WebConfigTest {

    @Test
    void registersApiCorsPolicy() {
        ExposedCorsRegistry registry = new ExposedCorsRegistry();
        new WebConfig(new String[] {"https://client.example.test"}).addCorsMappings(registry);

        CorsConfiguration configuration = registry.configurations().get(ApiPaths.API_PATTERN);
        assertEquals(List.of("https://client.example.test"), configuration.getAllowedOrigins());
        assertEquals(List.of("GET", "POST", "PUT", "OPTIONS"), configuration.getAllowedMethods());
        assertEquals(List.of("*"), configuration.getAllowedHeaders());
    }

    private static class ExposedCorsRegistry extends CorsRegistry {

        Map<String, CorsConfiguration> configurations() {
            return getCorsConfigurations();
        }
    }
}
