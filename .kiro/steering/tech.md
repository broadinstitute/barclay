# Tech Stack

## Language & Runtime

- Java 21 (toolchain-managed via Gradle)
- Source compatibility targets Java 17+

## Build System

- Gradle 8.12 (use the wrapper: `./gradlew`)
- Plugins: `java-library`, `maven-publish`, `signing`, `jacoco`, `com.palantir.git-version`

## Key Dependencies

| Scope | Dependency | Version |
|-------|-----------|---------|
| API | jopt-simple | 5.0.3 |
| API | Gson | 2.8.9 |
| API | FreeMarker | 2.3.30 |
| Implementation | commons-lang3 | 3.4 |
| Implementation | log4j-api | 2.17.1 |
| Test | TestNG | 7.7.0 |
| Test | Mockito | 4.6.1 |
| Test | commons-io | 2.11.0 |

## Common Commands

```bash
# Compile
./gradlew compileJava

# Run all tests
./gradlew test

# Tests with coverage report
./gradlew test jacocoTestReport

# Publish snapshot to Artifactory
./gradlew publish

# Publish to local Maven repo
./gradlew publishToMavenLocal

# Full build (compile + test)
./gradlew build
```

## Compiler Settings

All production and test code is compiled with:
- `-proc:none` (no annotation processing)
- `-Xlint:all` (all warnings enabled)
- `-Werror` (warnings are errors)
- `-Xdiags:verbose`

Fix all warnings before submitting changes.

## Testing

- Framework: TestNG (not JUnit)
- Tests never cache (`upToDateWhen { false }`)
- Coverage: JaCoCo (XML + HTML reports)

## Publishing

- Releases → Maven Central (Sonatype)
- Snapshots → Broad Artifactory / Google Artifact Registry
- Versioning: git-based via `com.palantir.git-version`; snapshots append `-SNAPSHOT`
