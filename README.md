# API Automation Framework

A reusable API automation framework built using Java 17, RestAssured, TestNG and Maven.

## Tech Stack

- Java 17
- RestAssured – API testing
- TestNG – Test execution and assertions
- Jackson – JSON test data handling
- SLF4J and Logback – Logging
- Maven – Dependency and build management
- GitHub Actions – Continuous Integration

## Project Architecture

```text
src
├── main
│   ├── java
│   │   └── framework
│   │       ├── clients       # API request methods
│   │       ├── models        # Request and response models
│   │       ├── config        # Configuration and request spec factory
│   │       └── utilities     # Reusable helper methods
│   └── resources
│       └── config.properties
└── test
    ├── java
    │   └── tests             # TestNG tests and assertions
    └── resources
        └── testdata          # External JSON test data
```

## Design Patterns

- **Singleton:** Shares one ConfigManager instance.
- **Factory:** Creates request specifications.
- **Builder:** Builds Post objects step by step.

## Running Tests

Run all tests using:

```bash
mvn clean test
```

## How to Add a New API Test

1. Add the API request method to the appropriate client class.
2. Create or reuse a model for the request data.
3. Add test data in `src/test/resources/testdata` if required.
4. Write a TestNG test in `src/test/java/tests`.
5. Add assertions to validate the response.
6. Run the tests using `mvn clean test`.

## Continuous Integration

GitHub Actions automatically runs the test suite on pushes and pull requests to the `main` branch.

TestNG reports are uploaded as workflow artifacts.