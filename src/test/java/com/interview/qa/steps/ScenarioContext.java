package com.interview.qa.steps;

import com.interview.qa.api.RequestCapture;
import io.restassured.response.Response;

public class ScenarioContext {
    private final RequestCapture requestCapture = new RequestCapture();

    private Response lastResponse;
    private String authorizedToken;

    public RequestCapture requestCapture() {
        return requestCapture;
    }

    public Response lastResponse() {
        return lastResponse;
    }

    public void setLastResponse(Response lastResponse) {
        this.lastResponse = lastResponse;
    }

    public String authorizedToken() {
        return authorizedToken;
    }

    public void setAuthorizedToken(String authorizedToken) {
        this.authorizedToken = authorizedToken;
    }
}
