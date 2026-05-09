package com.interview.qa.api;

import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public final class ApiSpecs {
    private static final int CONNECTION_TIMEOUT_MS = 5_000;
    private static final int SOCKET_TIMEOUT_MS = 10_000;

    private ApiSpecs() {
    }

    public static RequestSpecification jsonRequest() {
        return given()
                .config(RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", CONNECTION_TIMEOUT_MS)
                        .setParam("http.socket.timeout", SOCKET_TIMEOUT_MS)))
                .baseUri(ApiConfig.baseUrl())
                .accept(ContentType.JSON)
                .log().ifValidationFails();
    }

    public static RequestSpecification jsonBodyRequest() {
        return jsonRequest()
                .contentType(ContentType.JSON);
    }
}
