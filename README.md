# Bonus User Session Rest Assured Tests

Standalone Java automation project for the bonus task. It uses Cucumber for BDD scenarios and Rest Assured for API requests.

## Prerequisites

- Java 17 or newer
- Internet access on the first run so the Maven wrapper can download Maven and test dependencies

Maven does not need to be installed globally.

## Run Tests

From this folder, run the two required bonus scenarios:

```powershell
.\mvnw test
```

Override the API base URL if needed:

```powershell
.\mvnw test -Dbase.url=https://py46gewu4m.execute-api.eu-west-1.amazonaws.com/singular
```

## Covered Scenarios

- Valid session: authorize, assert the UUID token, call `/info` with the extracted token, verify the outgoing `Authorization` header, and assert the returned user data.
- Invalid session: call `/info` with `Authorization: invalid-token` and assert the documented mock API success response.

## Mock API Note

The task document says that `/authorize` and `/info` always return success because they are mock endpoints. These tests intentionally document that behavior: the invalid-session scenario still asserts `code = 10` and `message = SUCCESS`.

Reports are generated under `target/`, including `target/cucumber-report.html`.
