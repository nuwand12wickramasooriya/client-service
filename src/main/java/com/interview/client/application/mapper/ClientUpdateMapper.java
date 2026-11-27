package com.interview.client.application.mapper;

import com.interview.client.api.request.ClientUpdateRequest;
import com.interview.client.api.response.ClientUpdateResponse;
import com.interview.client.application.dto.ClientDTO;
import org.springframework.stereotype.Component;

@Component
public class ClientUpdateMapper {

    public ClientDTO toApplicationDTO(Long id, ClientUpdateRequest request) {
        return new ClientDTO(id, request.name(), request.email(), request.phone(), null);
    }

    public ClientUpdateResponse toResponse(ClientDTO client) {
        return new ClientUpdateResponse(true, "Client updated successfully", client);
    }
}
