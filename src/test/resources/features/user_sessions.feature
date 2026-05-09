Feature: User information sessions
  The mock API returns user information for valid and invalid sessions.
  These scenarios verify the requested Rest Assured scripting flow and document the mock behavior.

  @required @valid-session
  Scenario: Retrieve user information when the session is valid
    Given I authorize with username "qa_user" and password "qa_password"
    Then the authorization response should be successful
    And the authorization token should be a valid UUID
    When I request user information with the authorized token
    Then the user information request should include the authorized token
    And the user information response should be successful
    And the response should contain the expected user information

  @required @invalid-session
  Scenario: Retrieve user information when the session token is invalid
    When I request user information with invalid token "invalid-token"
    Then the user information response should be successful
    And the response should contain the expected user information
