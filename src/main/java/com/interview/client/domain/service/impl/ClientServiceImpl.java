package com.interview.client.domain.service.impl;

import com.interview.client.domain.entity.ClientMaster;
import com.interview.client.domain.exception.ResourceNotFoundException;
import com.interview.client.domain.repository.ClientRepository;
import com.interview.client.domain.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    @Override
    @Transactional
    public ClientMaster createClient(String name, String email, String phone) {
        ClientMaster client = new ClientMaster();
        client.setName(name.trim());
        client.setEmail(email);
        client.setPhone(phone);
        return clientRepository.save(client);
    }

    @Override
    @Transactional
    public ClientMaster updateClient(Long id, String name, String email, String phone) {
        ClientMaster client = findClient(id);
        client.setName(name.trim());
        client.setEmail(email);
        client.setPhone(phone);
        return clientRepository.save(client);
    }

    @Override
    @Transactional(readOnly = true)
    public ClientMaster getClientById(Long id) {
        return findClient(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClientMaster> getClients(Pageable pageable) {
        return clientRepository.findAll(pageable);
    }

    private ClientMaster findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + id));
    }
}
