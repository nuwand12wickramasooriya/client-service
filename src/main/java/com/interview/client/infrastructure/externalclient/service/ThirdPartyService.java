package com.interview.client.infrastructure.externalclient.service;

import com.interview.client.domain.exception.ExternalServiceException;
import com.interview.client.domain.model.ExternalUser;
import com.interview.client.domain.service.ExternalUserService;
import com.interview.client.infrastructure.externalclient.dto.ExternalUserResponse;
import com.interview.client.infrastructure.externalclient.mapper.ExternalUserMapper;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class ThirdPartyService implements ExternalUserService {

    private static final String USERS_URL = "https://jsonplaceholder.typicode.com/users";

    private final RestTemplate restTemplate;
    private final ExternalUserMapper externalUserMapper;

    public List<ExternalUser> getUsers() {
        try {
            ExternalUserResponse[] users = restTemplate.getForObject(USERS_URL, ExternalUserResponse[].class);
            if (users == null) {
                throw new ExternalServiceException("External user service returned an empty response", null);
            }
            return externalUserMapper.toDomain(users);
        } catch (RestClientException exception) {
            throw new ExternalServiceException("External user service is currently unavailable", exception);
        }
    }
}
