package com.interview.client.api.controller;

import com.interview.client.api.ApiPaths;
import com.interview.client.api.response.ApiResponse;
import com.interview.client.application.dto.ExternalUserDTO;
import com.interview.client.infrastructure.externalclient.service.ExternalUserApplicationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ExternalUserController {

    private final ExternalUserApplicationService externalUserApplicationService;

    @GetMapping(ApiPaths.EXTERNAL_USERS)
    public ApiResponse<List<ExternalUserDTO>> getUsers() {
        return ApiResponse.success(
                "External users retrieved successfully",
                externalUserApplicationService.getUsers());
    }
}
