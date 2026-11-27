package com.interview.client.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import com.interview.client.api.request.ClientUpdateRequest;
import com.interview.client.api.response.ClientUpdateResponse;
import com.interview.client.application.dto.ClientDTO;
import com.interview.client.application.mapper.ClientUpdateMapper;
import com.interview.client.application.service.ClientApplicationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ClientUpdateControllerTest {

    @Mock
    private ClientApplicationService clientApplicationService;

    @Test
    void updateClientMapsRequestAndReturnsResponse() {
        ClientDTO updated = new ClientDTO(5L, "Alice", "alice@example.test", "123", null);
        when(clientApplicationService.updateClient(eq(5L), any(ClientDTO.class))).thenReturn(updated);
        ClientUpdateController controller =
                new ClientUpdateController(clientApplicationService, new ClientUpdateMapper());

        ClientUpdateResponse response = controller.updateClient(
                5L, new ClientUpdateRequest("Alice", "alice@example.test", "123"));

        assertEquals(true, response.success());
        assertEquals("Client updated successfully", response.message());
        assertEquals(updated, response.data());
    }
}
