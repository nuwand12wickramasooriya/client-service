package com.interview.client.api.controller;

import com.interview.client.api.ApiPaths;
import com.interview.client.application.mapper.ClientUpdateMapper;
import com.interview.client.api.request.ClientUpdateRequest;
import com.interview.client.api.response.ClientUpdateResponse;
import com.interview.client.application.service.ClientApplicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Validated
public class ClientUpdateController {

    private final ClientApplicationService clientApplicationService;
    private final ClientUpdateMapper clientUpdateMapper;

    @PutMapping(ApiPaths.CLIENT_BY_ID)
    public ClientUpdateResponse updateClient(
            @PathVariable @Positive(message = "Id must be positive") Long id,
            @Valid @RequestBody ClientUpdateRequest request) {
        return clientUpdateMapper.toResponse(clientApplicationService.updateClient(
                id, clientUpdateMapper.toApplicationDTO(id, request)));
    }
}
