package com.interview.client.api.controller;

import com.interview.client.api.ApiPaths;
import com.interview.client.api.request.ClientCreationRequest;
import com.interview.client.api.response.ClientCreationResponse;
import com.interview.client.application.dto.ClientDTO;
import com.interview.client.application.service.ClientApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ClientCreateController {

    private final ClientApplicationService clientApplicationService;

    @PostMapping(ApiPaths.CLIENTS)
    public ResponseEntity<ClientCreationResponse> createClient(@Valid @RequestBody ClientCreationRequest request) {
        clientApplicationService.createClient(
                new ClientDTO(null, request.name(), request.email(), request.phone(), null));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ClientCreationResponse(true, "Client created successfully"));
    }
}
