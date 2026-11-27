package com.interview.client.platform.config;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.web.client.RestTemplate;

class RestTemplateConfigTest {

    @Test
    void configuresConnectAndReadTimeouts() {
        RestTemplateBuilder builder = mock(RestTemplateBuilder.class);
        RestTemplate restTemplate = mock(RestTemplate.class);
        when(builder.setConnectTimeout(Duration.ofSeconds(3))).thenReturn(builder);
        when(builder.setReadTimeout(Duration.ofSeconds(5))).thenReturn(builder);
        when(builder.build()).thenReturn(restTemplate);

        assertSame(restTemplate, new RestTemplateConfig().restTemplate(builder));

        verify(builder).setConnectTimeout(Duration.ofSeconds(3));
        verify(builder).setReadTimeout(Duration.ofSeconds(5));
        verify(builder).build();
    }
}
