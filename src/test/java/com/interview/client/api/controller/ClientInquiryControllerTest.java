package com.interview.client.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.interview.client.api.response.ClientInquiryResponse;
import com.interview.client.api.response.PageResponse;
import com.interview.client.application.dto.ClientDTO;
import com.interview.client.application.service.ClientApplicationService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class ClientInquiryControllerTest {

    @Mock
    private ClientApplicationService clientApplicationService;

    @Test
    void getClientByIdReturnsInquiryResponse() {
        ClientDTO client = new ClientDTO(1L, "Alice", null, null, null);
        when(clientApplicationService.getClientById(1L)).thenReturn(client);
        ClientInquiryController controller = new ClientInquiryController(clientApplicationService);

        ClientInquiryResponse response = controller.getClientById(1L);

        assertEquals(true, response.success());
        assertEquals("Client retrieved successfully", response.message());
        assertEquals(client, response.data());
    }

    @Test
    void getClientsReturnsPageResponse() {
        Pageable pageable = PageRequest.of(1, 10, org.springframework.data.domain.Sort.by("id"));
        Page<ClientDTO> clients = new PageImpl<>(List.of(new ClientDTO(11L, "Alice", null, null, null)),
                pageable, 11);
        when(clientApplicationService.getClients(pageable)).thenReturn(clients);
        ClientInquiryController controller = new ClientInquiryController(clientApplicationService);

        PageResponse<ClientDTO> response = controller.getClients(1);

        assertEquals(List.of(new ClientDTO(11L, "Alice", null, null, null)), response.content());
        assertEquals(1, response.currentPage());
        assertEquals(2, response.totalPages());
        assertEquals(11, response.totalElements());
    }
}
