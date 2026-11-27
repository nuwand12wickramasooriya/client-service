package com.interview.client.platform.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

@Slf4j
@Component
public class RequestResponseLoggingFilter extends OncePerRequestFilter {

    private static final int MAX_REQUEST_BODY_LENGTH = 8 * 1024;
    private static final int MAX_LOG_BODY_LENGTH = 8 * 1024;
    private static final Pattern SENSITIVE_JSON_VALUE = Pattern.compile(
            "(?i)(\"(?:email|phone|password|token)\"\\s*:\\s*\")[^\"]*(\")");

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        ContentCachingRequestWrapper wrappedRequest =
                new ContentCachingRequestWrapper(request, MAX_REQUEST_BODY_LENGTH);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);

        try {
            filterChain.doFilter(wrappedRequest, wrappedResponse);
        } finally {
            logRequestAndResponse(wrappedRequest, wrappedResponse);
            wrappedResponse.copyBodyToResponse();
        }
    }

    private void logRequestAndResponse(
            ContentCachingRequestWrapper request,
            ContentCachingResponseWrapper response) {
        log.info("================ REQUEST ================\nMethod : {}\nURL : {}\nRequest Body :\n{}",
                request.getMethod(),
                request.getRequestURI(),
                bodyAsText(request.getContentAsByteArray(), request.getCharacterEncoding(),
                        request.getContentType()));
        log.info("================ RESPONSE ===============\nStatus : {}\nResponse Body :\n{}",
                response.getStatus(),
                bodyAsText(response.getContentAsByteArray(), response.getCharacterEncoding(),
                        response.getContentType()));
    }

    private String bodyAsText(byte[] body, String encoding, String contentType) {
        if (body.length == 0 || contentType == null || !contentType.contains("json")) {
            return body.length == 0 ? "<empty>" : "<non-JSON body omitted>";
        }
        Charset charset = encoding == null ? StandardCharsets.UTF_8 : Charset.forName(encoding);
        String text = new String(body, charset);
        boolean truncated = text.length() > MAX_LOG_BODY_LENGTH;
        if (truncated) {
            text = text.substring(0, MAX_LOG_BODY_LENGTH) + "... [truncated]";
        }
        return SENSITIVE_JSON_VALUE.matcher(text).replaceAll("$1[REDACTED]$2");
    }
}
