# RestAssuredPracticeTest

Simple Maven-based Java project with API tests using REST Assured and TestNG.

## Prerequisites
- Java 21 (JDK)
- Maven (3.8+ recommended)
- IntelliJ IDEA 2025.2.1 on Windows

## Build & run tests (Windows)
Check environment:
mvn -v
java -version

Run all tests:
mvn clean test

Run a single TestNG class (example):
mvn -Dtest=com.example.MyTest test

## Running tests in IntelliJ
- Open the project (`pom.xml`) in IntelliJ IDEA.
- Use the Maven tool window: Lifecycle → `test`.
- Or right-click a test class under `src/test/java` and choose Run.

## Project configuration
- Java source/target: 21 (configured in `pom.xml`).
- Tests use TestNG and REST Assured (test scope) as declared in `pom.xml`.

## Project layout
- `src/main/java` - (empty / application code if added)
- `src/test/java` - Test classes (REST Assured + TestNG)
- `pom.xml` - Maven configuration

## Key dependencies (as in `pom.xml`)
- `io.rest-assured:rest-assured:5.4.0`
- `org.testng:testng:7.8.0`
- `io.rest-assured:json-path:5.4.0`
- `com.fasterxml.jackson.core:jackson-databind:2.15.2`

## Notes
- Tests are declared with scope `test`, so they run during the Maven `test` phase.
- Ensure IntelliJ is set to use JDK 21 for the project and Maven runner.
