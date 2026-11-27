package com.interview.client.infrastructure.externalclient.mapper;

import com.interview.client.infrastructure.externalclient.dto.ExternalUserResponse;
import com.interview.client.domain.model.ExternalUser;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ExternalUserMapper {

    public List<ExternalUser> toDomain(ExternalUserResponse[] users) {
        return Arrays.stream(users)
                .map(user -> new ExternalUser(user.id(), user.name()))
                .toList();
    }
}
