package com.interview.client.infrastructure.externalclient.service;

import com.interview.client.domain.exception.ExternalServiceException;
import com.interview.client.domain.model.ExternalUser;
import com.interview.client.domain.service.ExternalUserService;
import com.interview.client.infrastructure.externalclient.dto.ExternalUserResponse;
import com.interview.client.infrastructure.externalclient.mapper.ExternalUserMapper;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class ThirdPartyService implements ExternalUserService {

    private final RestTemplate restTemplate;
    private final ExternalUserMapper externalUserMapper;
    private final String usersUrl;

    public ThirdPartyService(
            RestTemplate restTemplate,
            ExternalUserMapper externalUserMapper,
            @Value("${app.external-users.url}") String usersUrl) {
        this.restTemplate = restTemplate;
        this.externalUserMapper = externalUserMapper;
        this.usersUrl = usersUrl;
    }

    public List<ExternalUser> getUsers() {
        try {
            ExternalUserResponse[] users = restTemplate.getForObject(usersUrl, ExternalUserResponse[].class);
            if (users == null) {
                throw new ExternalServiceException("External user service returned an empty response", null);
            }
            return externalUserMapper.toDomain(users);
        } catch (RestClientException exception) {
            throw new ExternalServiceException("External user service is currently unavailable", exception);
        }
    }
}
