package com.interview.qa.api;

import io.restassured.response.Response;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.not;

public final class UserSessionAssertions {
    private static final String UUID_PATTERN =
            "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";

    private UserSessionAssertions() {
    }

    public static void assertAuthorizationSuccess(Response response) {
        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("code", equalTo(10))
                .body("message", equalTo("success"))
                .body("token", not(blankOrNullString()));
    }

    public static void assertTokenIsUuid(String token) {
        assertThat(token, matchesPattern(UUID_PATTERN));
    }

    public static void assertAuthorizationHeaderSent(String actualHeader, String expectedToken) {
        assertThat(actualHeader, equalTo(expectedToken));
    }

    public static void assertUserInfoSuccess(Response response) {
        response.then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("code", equalTo(10))
                .body("message", equalTo("SUCCESS"));
    }

    public static void assertExpectedUserInformation(Response response, ExpectedUserInfo expected) {
        response.then()
                .log().ifValidationFails()
                .body("data.name", equalTo(expected.name()))
                .body("data.surname", equalTo(expected.surname()))
                .body("data.age", equalTo(expected.age()))
                .body("data.gender", equalTo(expected.gender()))
                .body("data.language", equalTo(expected.language()))
                .body("data.status", equalTo(expected.status()))
                .body("data.isBlocked", equalTo(expected.isBlocked()));
    }
}
