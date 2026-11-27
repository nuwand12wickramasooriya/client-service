package com.interview.client.api;

public final class ApiPaths {

    public static final String API_PATTERN = "/api/**";
    public static final String CLIENTS = "/api/clients";
    public static final String CLIENT_BY_ID = CLIENTS + "/{id}";
    public static final String EXTERNAL_USERS = "/api/external/users";

    private ApiPaths() {
    }
}
