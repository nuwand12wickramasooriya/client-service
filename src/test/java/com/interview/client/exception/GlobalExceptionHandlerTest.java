package com.interview.client.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.interview.client.api.response.ApiResponse;
import jakarta.validation.ValidationException;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.MethodArgumentNotValidException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void mapsRequestValidationErrorsToBadRequest() throws NoSuchMethodException {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "request");
        bindingResult.addError(new FieldError("request", "name", "Name is required"));
        MethodParameter parameter = new MethodParameter(
                GlobalExceptionHandlerTest.class.getDeclaredMethod("validationTarget", String.class), 0);

        ResponseEntity<ApiResponse<Void>> response = handler.handleMethodArgumentNotValid(
                new MethodArgumentNotValidException(parameter, bindingResult));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("name: Name is required", response.getBody().message());
    }

    @Test
    void mapsValidationExceptionToBadRequest() {
        ResponseEntity<ApiResponse<Void>> response = handler.handleValidation(new ValidationException("Invalid"));

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid", response.getBody().message());
    }

    @Test
    void mapsResourceNotFoundToNotFound() {
        ResponseEntity<ApiResponse<Void>> response =
                handler.handleNotFound(new ResourceNotFoundException("Missing", null));

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Missing", response.getBody().message());
    }

    @Test
    void mapsExternalServiceFailureToBadGateway() {
        ResponseEntity<ApiResponse<Void>> response =
                handler.handleExternalService(new ExternalServiceException("Unavailable", null));

        assertEquals(HttpStatus.BAD_GATEWAY, response.getStatusCode());
        assertEquals("Unavailable", response.getBody().message());
    }

    @Test
    void mapsDataIntegrityFailureToConflict() {
        ResponseEntity<ApiResponse<Void>> response =
                handler.handleDataIntegrity(new DataIntegrityViolationException("Duplicate"));

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("A client with the supplied unique details already exists", response.getBody().message());
    }

    @Test
    void mapsUnexpectedExceptionToInternalServerError() {
        ResponseEntity<ApiResponse<Void>> response = handler.handleGeneric(new IllegalStateException("Failure"));

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals("An unexpected error occurred", response.getBody().message());
    }

    private void validationTarget(String value) {
    }
}
