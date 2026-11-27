package com.interview.client.api.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApiResponseTest {

    @Test
    void successIncludesDataAndMessage() {
        ApiResponse<String> response = ApiResponse.success("Completed", "result");

        assertEquals(new ApiResponse<>(true, "Completed", "result"), response);
    }

    @Test
    void failureOmitsData() {
        ApiResponse<Void> response = ApiResponse.failure("Failed");

        assertEquals(new ApiResponse<>(false, "Failed", null), response);
    }
}
