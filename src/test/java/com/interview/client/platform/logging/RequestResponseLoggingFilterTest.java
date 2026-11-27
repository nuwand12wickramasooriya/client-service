package com.interview.client.platform.logging;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

class RequestResponseLoggingFilterTest {

    @Test
    void redactsSensitiveJsonAndCopiesResponseBody() throws Exception {
        Logger logger = (Logger) LoggerFactory.getLogger(RequestResponseLoggingFilter.class);
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);

        String requestBody = "{\"email\":\"secret@example.test\"}";
        String responseBody = "{\"token\":\"secret-token\"}";
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/clients");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setCharacterEncoding(StandardCharsets.UTF_8.name());
        request.setContent(requestBody.getBytes(StandardCharsets.UTF_8));
        MockHttpServletResponse response = new MockHttpServletResponse();
        RequestResponseLoggingFilter filter = new RequestResponseLoggingFilter();

        try {
            filter.doFilter(request, response, (wrappedRequest, wrappedResponse) -> {
                wrappedRequest.getInputStream().readAllBytes();
                wrappedResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
                wrappedResponse.getWriter().write(responseBody);
            });

            String loggedMessages = appender.list.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .collect(Collectors.joining("\n"));
            assertTrue(loggedMessages.contains("\"email\":\"[REDACTED]\""));
            assertTrue(loggedMessages.contains("\"token\":\"[REDACTED]\""));
            assertFalse(loggedMessages.contains("secret@example.test"));
            assertFalse(loggedMessages.contains("secret-token"));
            assertEquals(responseBody, response.getContentAsString());
        } finally {
            logger.detachAppender(appender);
        }
    }

    @Test
    void omitsNonJsonBodiesAndTruncatesLongJsonResponse() throws Exception {
        Logger logger = (Logger) LoggerFactory.getLogger(RequestResponseLoggingFilter.class);
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);

        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/clients");
        request.setContentType(MediaType.TEXT_PLAIN_VALUE);
        request.setContent("plain request".getBytes(StandardCharsets.UTF_8));
        MockHttpServletResponse nonJsonResponse = new MockHttpServletResponse();
        RequestResponseLoggingFilter filter = new RequestResponseLoggingFilter();

        try {
            filter.doFilter(request, nonJsonResponse, (wrappedRequest, wrappedResponse) -> {
                wrappedRequest.getInputStream().readAllBytes();
                wrappedResponse.setContentType(MediaType.TEXT_PLAIN_VALUE);
                wrappedResponse.getWriter().write("plain response");
            });

            String nonJsonMessages = appender.list.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .collect(Collectors.joining("\n"));
            assertTrue(nonJsonMessages.contains("<non-JSON body omitted>"));
            assertFalse(nonJsonMessages.contains("plain request"));
            assertFalse(nonJsonMessages.contains("plain response"));

            appender.list.clear();
            MockHttpServletResponse longResponse = new MockHttpServletResponse();
            String longJsonBody = "{\"data\":\"" + "x".repeat(8192) + "\"}";
            filter.doFilter(new MockHttpServletRequest("GET", "/api/clients"),
                    longResponse,
                    (wrappedRequest, wrappedResponse) -> {
                        wrappedResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
                        wrappedResponse.getWriter().write(longJsonBody);
                    });

            String longResponseMessages = appender.list.stream()
                    .map(ILoggingEvent::getFormattedMessage)
                    .collect(Collectors.joining("\n"));
            assertTrue(longResponseMessages.contains("... [truncated]"));
            assertEquals(longJsonBody, longResponse.getContentAsString());
        } finally {
            logger.detachAppender(appender);
        }
    }
}
