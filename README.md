# RestAssured Test Project

Test `restful-api.dev` using the Rest Assured library.

## Requirements

- Java 11+ (or project JDK)
- Gradle
- Internet access to reach `restful-api.dev`
- Keys generated and added to the config

## Run tests

- On Windows :  `./gradlew test --tests runners.TestRunner`

JUnit Test reports gets generated under app\build\reports\tests\test\index.html
Cucumber reports gets generated at RestAssuredTest\app\target\cucumber-report.html

## Test design overview

- Tests use Rest Assured to exercise the API and the existing project design.
- Each test isolates a single behavior.
- Information flows between the rest calls in a given test case.

## Implementation notes

- Follow the same structure and naming as existing test files:
    - Use the project's request/response DTOs and helper builders.
    - Keep tests deterministic: use unique identifiers where needed and clean up created resources.