package com.interview.client.infrastructure.externalclient.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.interview.client.domain.model.ExternalUser;
import com.interview.client.infrastructure.externalclient.dto.ExternalUserResponse;
import java.util.List;
import org.junit.jupiter.api.Test;

class ExternalUserMapperTest {

    private final ExternalUserMapper mapper = new ExternalUserMapper();

    @Test
    void mapsExternalResponsesToDomainUsers() {
        List<ExternalUser> result = mapper.toDomain(new ExternalUserResponse[] {
                new ExternalUserResponse(1L, "Alice"),
                new ExternalUserResponse(2L, "Bob")
        });

        assertEquals(List.of(new ExternalUser(1L, "Alice"), new ExternalUser(2L, "Bob")), result);
    }
}
