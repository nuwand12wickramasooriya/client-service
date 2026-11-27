package com.interview.client.application.service.impl;

import com.interview.client.application.dto.ClientDTO;
import com.interview.client.exception.ResourceNotFoundException;
import com.interview.client.application.service.ClientApplicationService;
import com.interview.client.domain.entity.ClientMaster;
import com.interview.client.domain.service.ClientService;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientApplicationServiceImpl implements ClientApplicationService {

    private final ClientService clientService;

    @Override
    public ClientDTO createClient(ClientDTO client) {
        return toDTO(clientService.createClient(client.name(), client.email(), client.phone()));
    }

    @Override
    public ClientDTO updateClient(Long id, ClientDTO client) {
        return mapClient(() -> clientService.updateClient(id, client.name(), client.email(), client.phone()));
    }

    @Override
    public ClientDTO getClientById(Long id) {
        return mapClient(() -> clientService.getClientById(id));
    }

    @Override
    public Page<ClientDTO> getClients(Pageable pageable) {
        return clientService.getClients(pageable).map(this::toDTO);
    }

    private ClientDTO mapClient(Supplier<ClientMaster> operation) {
        try {
            return toDTO(operation.get());
        } catch (com.interview.client.domain.exception.ResourceNotFoundException exception) {
            throw new ResourceNotFoundException(exception.getMessage(), exception);
        }
    }

    private ClientDTO toDTO(ClientMaster client) {
        return new ClientDTO(
                client.getId(),
                client.getName(),
                client.getEmail(),
                client.getPhone(),
                client.getCreatedDate());
    }
}
