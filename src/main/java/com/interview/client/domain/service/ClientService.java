package com.interview.client.domain.service;

import com.interview.client.domain.entity.ClientMaster;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClientService {

    ClientMaster createClient(String name, String email, String phone);

    ClientMaster updateClient(Long id, String name, String email, String phone);

    ClientMaster getClientById(Long id);

    Page<ClientMaster> getClients(Pageable pageable);
}
