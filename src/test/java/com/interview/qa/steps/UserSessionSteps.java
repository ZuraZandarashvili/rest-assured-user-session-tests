package com.interview.qa.steps;

import com.interview.qa.api.ExpectedUserInfo;
import com.interview.qa.api.UserSessionAssertions;
import com.interview.qa.api.UserSessionClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class UserSessionSteps {
    private final UserSessionClient client = new UserSessionClient();
    private final ScenarioContext context = new ScenarioContext();

    @Given("I authorize with username {string} and password {string}")
    public void iAuthorizeWithUsernameAndPassword(String username, String password) {
        context.setLastResponse(client.authorize(username, password));
    }

    @Then("the authorization response should be successful")
    public void theAuthorizationResponseShouldBeSuccessful() {
        Response response = context.lastResponse();

        UserSessionAssertions.assertAuthorizationSuccess(response);
        context.setAuthorizedToken(response.jsonPath().getString("token"));
    }

    @Then("the authorization token should be a valid UUID")
    public void theAuthorizationTokenShouldBeAValidUuid() {
        UserSessionAssertions.assertTokenIsUuid(context.authorizedToken());
    }

    @When("I request user information with the authorized token")
    public void iRequestUserInformationWithTheAuthorizedToken() {
        context.setLastResponse(client.getUserInfo(context.authorizedToken(), context.requestCapture()));
    }

    @When("I request user information with invalid token {string}")
    public void iRequestUserInformationWithInvalidToken(String token) {
        context.setLastResponse(client.getUserInfo(token, context.requestCapture()));
    }

    @Then("the user information request should include the authorized token")
    public void theUserInformationRequestShouldIncludeTheAuthorizedToken() {
        UserSessionAssertions.assertAuthorizationHeaderSent(
                context.requestCapture().lastHeader("Authorization"),
                context.authorizedToken()
        );
    }

    @Then("the user information response should be successful")
    public void theUserInformationResponseShouldBeSuccessful() {
        UserSessionAssertions.assertUserInfoSuccess(context.lastResponse());
    }

    @Then("the response should contain the expected user information")
    public void theResponseShouldContainTheExpectedUserInformation() {
        UserSessionAssertions.assertExpectedUserInformation(
                context.lastResponse(),
                ExpectedUserInfo.johnDoeRegistered()
        );
    }
}
