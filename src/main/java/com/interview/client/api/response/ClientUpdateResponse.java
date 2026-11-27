package com.interview.client.api.response;

import com.interview.client.application.dto.ClientDTO;

public record ClientUpdateResponse(boolean success, String message, ClientDTO data) {
}
