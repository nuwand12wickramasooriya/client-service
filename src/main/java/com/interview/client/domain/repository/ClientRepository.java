package com.interview.client.domain.repository;

import com.interview.client.domain.entity.ClientMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientMaster, Long> {
}
