package com.interview.client.domain.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.interview.client.domain.entity.ClientMaster;
import com.interview.client.domain.exception.ResourceNotFoundException;
import com.interview.client.domain.repository.ClientRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    @Test
    void createClientTrimsNameAndPersistsClient() {
        when(clientRepository.save(org.mockito.ArgumentMatchers.any(ClientMaster.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ClientMaster result = clientService.createClient("  Alice Smith  ", "alice@example.test", "123");

        assertEquals("Alice Smith", result.getName());
        assertEquals("alice@example.test", result.getEmail());
        assertEquals("123", result.getPhone());
        verify(clientRepository).save(result);
    }

    @Test
    void updateClientChangesFieldsAndSaves() {
        ClientMaster existing = client(7L, "Old name");
        when(clientRepository.findById(7L)).thenReturn(Optional.of(existing));
        when(clientRepository.save(existing)).thenReturn(existing);

        ClientMaster result = clientService.updateClient(7L, "  New name ", "new@example.test", "456");

        assertSame(existing, result);
        assertEquals("New name", result.getName());
        assertEquals("new@example.test", result.getEmail());
        assertEquals("456", result.getPhone());
        verify(clientRepository).save(existing);
    }

    @Test
    void updateClientThrowsWhenClientDoesNotExist() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> clientService.updateClient(99L, "Name", null, null));

        assertEquals("Client not found with id: 99", exception.getMessage());
    }

    @Test
    void getClientByIdReturnsExistingClient() {
        ClientMaster existing = client(8L, "Existing");
        when(clientRepository.findById(8L)).thenReturn(Optional.of(existing));

        assertSame(existing, clientService.getClientById(8L));
    }

    @Test
    void getClientByIdThrowsWhenClientDoesNotExist() {
        when(clientRepository.findById(9L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.getClientById(9L));
    }

    @Test
    void getClientsReturnsRepositoryPage() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<ClientMaster> expected = new PageImpl<>(List.of(client(1L, "One")), pageable, 1);
        when(clientRepository.findAll(pageable)).thenReturn(expected);

        assertSame(expected, clientService.getClients(pageable));
    }

    private ClientMaster client(Long id, String name) {
        ClientMaster client = new ClientMaster();
        client.setId(id);
        client.setName(name);
        return client;
    }
}
