package com.interview.qa.api;

import io.restassured.response.Response;

import java.util.Map;

public class UserSessionClient {
    public Response authorize(String username, String password) {
        return ApiSpecs.jsonBodyRequest()
                .body(Map.of(
                        "username", username,
                        "password", password
                ))
                .when()
                .post(ApiEndpoints.AUTHORIZE);
    }

    public Response getUserInfo(String token, RequestCapture requestCapture) {
        return ApiSpecs.jsonRequest()
                .filter(requestCapture.captureHeader("Authorization"))
                .header("Authorization", token)
                .when()
                .get(ApiEndpoints.INFO);
    }
}
