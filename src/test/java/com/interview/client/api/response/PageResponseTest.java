package com.interview.client.api.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

class PageResponseTest {

    @Test
    void mapsPageContentAndMetadata() {
        Page<String> page = new PageImpl<>(List.of("one", "two"), PageRequest.of(1, 2), 5);

        PageResponse<String> response = PageResponse.from(page);

        assertEquals(List.of("one", "two"), response.content());
        assertEquals(1, response.currentPage());
        assertEquals(3, response.totalPages());
        assertEquals(5, response.totalElements());
    }
}
