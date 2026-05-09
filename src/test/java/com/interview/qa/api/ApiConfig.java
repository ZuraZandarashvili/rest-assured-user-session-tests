package com.interview.qa.api;

public final class ApiConfig {
    private static final String DEFAULT_BASE_URL = "https://py46gewu4m.execute-api.eu-west-1.amazonaws.com/singular";

    private ApiConfig() {
    }

    public static String baseUrl() {
        return System.getProperty("base.url", DEFAULT_BASE_URL);
    }
}
