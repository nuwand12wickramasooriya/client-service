package com.interview.client.infrastructure.externalclient.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.interview.client.domain.exception.ExternalServiceException;
import com.interview.client.domain.model.ExternalUser;
import com.interview.client.infrastructure.externalclient.dto.ExternalUserResponse;
import com.interview.client.infrastructure.externalclient.mapper.ExternalUserMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
class ThirdPartyServiceTest {

    private static final String TEST_USERS_URL = "https://example.test/users";

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private ExternalUserMapper externalUserMapper;

    @Test
    void getUsersMapsSuccessfulExternalResponse() {
        ExternalUserResponse[] response = {new ExternalUserResponse(1L, "Alice")};
        List<ExternalUser> expected = List.of(new ExternalUser(1L, "Alice"));
        when(restTemplate.getForObject(eq(TEST_USERS_URL), eq(ExternalUserResponse[].class))).thenReturn(response);
        when(externalUserMapper.toDomain(response)).thenReturn(expected);
        ThirdPartyService service = new ThirdPartyService(restTemplate, externalUserMapper, TEST_USERS_URL);

        assertSame(expected, service.getUsers());
        verify(restTemplate).getForObject(TEST_USERS_URL, ExternalUserResponse[].class);
        verify(externalUserMapper).toDomain(response);
    }

    @Test
    void getUsersThrowsWhenExternalResponseIsNull() {
        when(restTemplate.getForObject(eq(TEST_USERS_URL), eq(ExternalUserResponse[].class))).thenReturn(null);
        ThirdPartyService service = new ThirdPartyService(restTemplate, externalUserMapper, TEST_USERS_URL);

        ExternalServiceException exception = assertThrows(ExternalServiceException.class, service::getUsers);

        assertEquals("External user service returned an empty response", exception.getMessage());
        verify(externalUserMapper, never()).toDomain(any());
    }

    @Test
    void getUsersTranslatesRestClientFailure() {
        RestClientException cause = new RestClientException("Unavailable");
        when(restTemplate.getForObject(eq(TEST_USERS_URL), eq(ExternalUserResponse[].class))).thenThrow(cause);
        ThirdPartyService service = new ThirdPartyService(restTemplate, externalUserMapper, TEST_USERS_URL);

        ExternalServiceException exception = assertThrows(ExternalServiceException.class, service::getUsers);

        assertEquals("External user service is currently unavailable", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
