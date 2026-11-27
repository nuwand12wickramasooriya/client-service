package com.interview.client.infrastructure.externalclient.service;

import com.interview.client.application.dto.ExternalUserDTO;
import java.util.List;

public interface ExternalUserApplicationService {

    List<ExternalUserDTO> getUsers();
}
