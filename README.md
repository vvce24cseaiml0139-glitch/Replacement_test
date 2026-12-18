# Replacement_test

A Java 17 + Maven console calculator application (`newcalci.java` and `newcalcitest.java`) with JUnit 5 unit tests, JaCoCo code coverage, Jenkins CI pipeline, and SonarQube code-quality analysis.

## Features

- `add(double a, double b)`
- `subtract(double a, double b)`
- `multiply(double a, double b)`
- `divide(double a, double b)` (throws `IllegalArgumentException` on divide-by-zero)
- Interactive console menu (`com.calculator.newcalci`)

## Prerequisites

- Java 17 (JDK 17)
- Apache Maven 3.9+
- Jenkins (`http://localhost:8081`) and SonarQube (`http://localhost:9000`)

## Build, Test, and Run Locally (Windows PowerShell)

```powershell
mvn clean test
mvn -q compile exec:java
```

Or run from the packaged JAR:

```powershell
mvn package
java -jar target/Replacement_test-1.0.0.jar
```

Coverage XML report is generated at `target/site/jacoco/jacoco.xml`.

## Jenkins & SonarQube Integration

- **Jenkinsfile** (Windows Jenkins agent using `bat` steps):
  1. **Checkout** source from GitHub (`main`)
  2. **Build** with `mvn -B clean compile`
  3. **Test** with `mvn -B test` (also generates JaCoCo XML report)
  4. **Coverage** records JaCoCo report via Jenkins Coverage plugin (`recordCoverage`)
  5. **SonarQube Analysis** runs `mvn -B sonar:sonar` inside `withSonarQubeEnv('SonarQube')`
  6. **Quality Gate** enforces `waitForQualityGate abortPipeline: true`
  7. **Package** builds and archives `target/*.jar`
- **SonarQube** configuration in `pom.xml` sets `sonar.projectKey=Replacement_test`, `sonar.projectName=Replacement_test`, and `sonar.coverage.jacoco.xmlReportPaths`. No credentials or localhost URLs are hardcoded in the repository; Jenkins injects the SonarQube URL and token from Jenkins Credentials.
