package com.interview.client.application.dto;

import java.time.LocalDateTime;

public record ClientDTO(
        Long id,
        String name,
        String email,
        String phone,
        LocalDateTime createdDate) {
}
