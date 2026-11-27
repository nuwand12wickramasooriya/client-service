package com.interview.client.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.interview.client.application.dto.ClientDTO;
import com.interview.client.domain.entity.ClientMaster;
import com.interview.client.domain.service.ClientService;
import java.time.LocalDateTime;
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
class ClientApplicationServiceImplTest {

    @Mock
    private ClientService clientService;

    private ClientApplicationServiceImpl applicationService;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        applicationService = new ClientApplicationServiceImpl(clientService);
    }

    @Test
    void createClientMapsDomainResultToDto() {
        ClientMaster saved = client(12L, "Alice");
        saved.setEmail("alice@example.test");
        saved.setPhone("123");
        when(clientService.createClient("Alice", "alice@example.test", "123")).thenReturn(saved);

        ClientDTO result = applicationService.createClient(
                new ClientDTO(null, "Alice", "alice@example.test", "123", null));

        assertEquals(new ClientDTO(12L, "Alice", "alice@example.test", "123", saved.getCreatedDate()), result);
    }

    @Test
    void updateClientMapsDomainResultToDto() {
        ClientMaster updated = client(12L, "Updated");
        updated.setEmail("new@example.test");
        updated.setPhone("456");
        when(clientService.updateClient(12L, "Updated", "new@example.test", "456")).thenReturn(updated);

        ClientDTO result = applicationService.updateClient(
                12L, new ClientDTO(12L, "Updated", "new@example.test", "456", null));

        assertEquals("Updated", result.name());
        assertEquals("new@example.test", result.email());
        assertEquals("456", result.phone());
        assertEquals(12L, result.id());
    }

    @Test
    void getClientByIdTranslatesDomainNotFoundException() {
        com.interview.client.domain.exception.ResourceNotFoundException cause =
                new com.interview.client.domain.exception.ResourceNotFoundException("Missing client");
        when(clientService.getClientById(99L)).thenThrow(cause);

        com.interview.client.exception.ResourceNotFoundException exception = assertThrows(
                com.interview.client.exception.ResourceNotFoundException.class,
                () -> applicationService.getClientById(99L));

        assertEquals("Missing client", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    void getClientsMapsEachDomainResultToDto() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<ClientMaster> clients = new PageImpl<>(List.of(client(1L, "One")), pageable, 1);
        when(clientService.getClients(pageable)).thenReturn(clients);

        Page<ClientDTO> result = applicationService.getClients(pageable);

        assertEquals(List.of(new ClientDTO(
                1L, "One", null, null, LocalDateTime.of(2026, 1, 1, 0, 0))), result.getContent());
        verify(clientService).getClients(pageable);
    }

    private ClientMaster client(Long id, String name) {
        ClientMaster client = new ClientMaster();
        client.setId(id);
        client.setName(name);
        client.setCreatedDate(LocalDateTime.of(2026, 1, 1, 0, 0));
        return client;
    }
}
