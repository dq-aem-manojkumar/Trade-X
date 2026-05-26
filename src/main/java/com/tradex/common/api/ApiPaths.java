package com.tradex.common.api;

/**
 * Centralized API endpoint constants.
 */
public final class ApiPaths {

    private ApiPaths() {
    }

    /*
     * API versions
     */
    public static final String API = "/api";
    public static final String V1 = API + "/v1";

    /*
     * Resource roots
     */
    public static final String USERS = V1 + "/users";

    /*
     * Common segments
     */
    public static final String SYNC = "/sync";
    public static final String ME = "/me";


    public static final String[] PUBLIC_DOC_ENDPOINTS = {
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html"
    };
}