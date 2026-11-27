package com.interview.client.api.controller;

import com.interview.client.api.ApiPaths;
import com.interview.client.api.response.ClientInquiryResponse;
import com.interview.client.api.response.PageResponse;
import com.interview.client.application.dto.ClientDTO;
import com.interview.client.application.service.ClientApplicationService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Validated
public class ClientInquiryController {

    private static final int PAGE_SIZE = 10;

    private final ClientApplicationService clientApplicationService;

    @GetMapping(ApiPaths.CLIENT_BY_ID)
    public ClientInquiryResponse getClientById(@PathVariable @Positive Long id) {
        return new ClientInquiryResponse(
                true,
                "Client retrieved successfully",
                clientApplicationService.getClientById(id));
    }

    @GetMapping(ApiPaths.CLIENTS)
    public PageResponse<ClientDTO> getClients(
            @RequestParam(defaultValue = "0") @Min(value = 0, message = "Page must not be negative") Integer page) {
        return PageResponse.from(clientApplicationService.getClients(
                PageRequest.of(page, PAGE_SIZE, Sort.by(Sort.Direction.ASC, "id"))));
    }
}
