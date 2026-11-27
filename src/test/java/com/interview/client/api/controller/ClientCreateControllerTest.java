package com.interview.client.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.interview.client.api.request.ClientCreationRequest;
import com.interview.client.api.response.ClientCreationResponse;
import com.interview.client.application.dto.ClientDTO;
import com.interview.client.application.service.ClientApplicationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class ClientCreateControllerTest {

    @Mock
    private ClientApplicationService clientApplicationService;

    @Test
    void createClientMapsRequestAndReturnsCreatedResponse() {
        when(clientApplicationService.createClient(any(ClientDTO.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        ClientCreateController controller = new ClientCreateController(clientApplicationService);

        ResponseEntity<ClientCreationResponse> response =
                controller.createClient(new ClientCreationRequest("Alice", "alice@example.test", "123"));

        ArgumentCaptor<ClientDTO> clientCaptor = ArgumentCaptor.forClass(ClientDTO.class);
        verify(clientApplicationService).createClient(clientCaptor.capture());
        assertEquals(new ClientDTO(null, "Alice", "alice@example.test", "123", null), clientCaptor.getValue());
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(new ClientCreationResponse(true, "Client created successfully"), response.getBody());
    }
}
