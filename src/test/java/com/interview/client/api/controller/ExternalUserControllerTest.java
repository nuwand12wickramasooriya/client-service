package com.interview.client.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.interview.client.api.response.ApiResponse;
import com.interview.client.application.dto.ExternalUserDTO;
import com.interview.client.infrastructure.externalclient.service.ExternalUserApplicationService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ExternalUserControllerTest {

    @Mock
    private ExternalUserApplicationService externalUserApplicationService;

    @Test
    void getUsersReturnsApiResponseWithApplicationDtos() {
        List<ExternalUserDTO> users = List.of(new ExternalUserDTO(1L, "Alice"));
        when(externalUserApplicationService.getUsers()).thenReturn(users);
        ExternalUserController controller = new ExternalUserController(externalUserApplicationService);

        ApiResponse<List<ExternalUserDTO>> response = controller.getUsers();

        assertEquals(true, response.success());
        assertEquals("External users retrieved successfully", response.message());
        assertEquals(users, response.data());
    }
}
