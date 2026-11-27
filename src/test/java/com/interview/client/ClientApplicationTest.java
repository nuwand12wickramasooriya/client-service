package com.interview.client;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.mockito.MockedStatic;

class ClientApplicationTest {

    @Test
    void mainDelegatesToSpringApplication() {
        String[] args = {"--server.port=0"};
        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            springApplication.when(() -> SpringApplication.run(ClientApplication.class, args)).thenReturn(null);

            new ClientApplication().main(args);

            springApplication.verify(() -> SpringApplication.run(ClientApplication.class, args));
        }
    }
}
