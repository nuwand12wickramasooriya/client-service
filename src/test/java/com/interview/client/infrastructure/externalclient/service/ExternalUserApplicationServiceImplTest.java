package com.interview.client.infrastructure.externalclient.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.interview.client.application.dto.ExternalUserDTO;
import com.interview.client.domain.model.ExternalUser;
import com.interview.client.domain.service.ExternalUserService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExternalUserApplicationServiceImplTest {

    @Mock
    private ExternalUserService externalUserService;

    @Test
    void getUsersMapsDomainUsersToApplicationDtos() {
        when(externalUserService.getUsers()).thenReturn(List.of(new ExternalUser(1L, "Alice")));
        ExternalUserApplicationServiceImpl applicationService =
                new ExternalUserApplicationServiceImpl(externalUserService);

        assertEquals(List.of(new ExternalUserDTO(1L, "Alice")), applicationService.getUsers());
    }

    @Test
    void getUsersTranslatesDomainServiceException() {
        com.interview.client.domain.exception.ExternalServiceException cause =
                new com.interview.client.domain.exception.ExternalServiceException("Service unavailable", null);
        when(externalUserService.getUsers()).thenThrow(cause);
        ExternalUserApplicationServiceImpl applicationService =
                new ExternalUserApplicationServiceImpl(externalUserService);

        com.interview.client.exception.ExternalServiceException exception = assertThrows(
                com.interview.client.exception.ExternalServiceException.class,
                applicationService::getUsers);

        assertEquals("Service unavailable", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
