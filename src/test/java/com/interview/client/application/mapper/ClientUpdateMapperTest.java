package com.interview.client.application.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.interview.client.api.request.ClientUpdateRequest;
import com.interview.client.api.response.ClientUpdateResponse;
import com.interview.client.application.dto.ClientDTO;
import org.junit.jupiter.api.Test;

class ClientUpdateMapperTest {

    private final ClientUpdateMapper mapper = new ClientUpdateMapper();

    @Test
    void mapsUpdateRequestToApplicationDto() {
        ClientUpdateRequest request = new ClientUpdateRequest("Alice", "alice@example.test", "123");

        assertEquals(
                new ClientDTO(4L, "Alice", "alice@example.test", "123", null),
                mapper.toApplicationDTO(4L, request));
    }

    @Test
    void mapsApplicationDtoToUpdateResponse() {
        ClientDTO client = new ClientDTO(4L, "Alice", "alice@example.test", "123", null);

        ClientUpdateResponse response = mapper.toResponse(client);

        assertEquals(true, response.success());
        assertEquals("Client updated successfully", response.message());
        assertEquals(client, response.data());
    }
}
