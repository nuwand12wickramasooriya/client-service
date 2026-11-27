package com.interview.client.infrastructure.externalclient.service;

import com.interview.client.application.dto.ExternalUserDTO;
import com.interview.client.exception.ExternalServiceException;
import com.interview.client.domain.service.ExternalUserService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExternalUserApplicationServiceImpl implements ExternalUserApplicationService {

    private final ExternalUserService externalUserService;

    @Override
    public List<ExternalUserDTO> getUsers() {
        try {
            return externalUserService.getUsers().stream()
                    .map(user -> new ExternalUserDTO(user.id(), user.name()))
                    .toList();
        } catch (com.interview.client.domain.exception.ExternalServiceException exception) {
            throw new ExternalServiceException(exception.getMessage(), exception);
        }
    }
}
