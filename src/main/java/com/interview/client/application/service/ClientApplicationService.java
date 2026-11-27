package com.interview.client.application.service;

import com.interview.client.application.dto.ClientDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClientApplicationService {

    ClientDTO createClient(ClientDTO client);

    ClientDTO updateClient(Long id, ClientDTO client);

    ClientDTO getClientById(Long id);

    Page<ClientDTO> getClients(Pageable pageable);
}
