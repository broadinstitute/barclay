# Project Structure

```
barclay/
├── build.gradle              # Build configuration
├── gradlew                   # Gradle wrapper script
├── gradle/wrapper/           # Gradle wrapper jar + properties
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── joptsimple/              # Customized jopt-simple fork (BarclayOptionParser)
│   │   │   └── org/broadinstitute/barclay/
│   │   │       ├── argparser/           # Core argument parsing & annotations
│   │   │       ├── help/                # Documentation generation (doclets, templates)
│   │   │       │   └── scanners/        # Custom annotation scanners
│   │   │       └── utils/               # Shared utility classes
│   │   └── resources/                   # FreeMarker templates, etc.
│   └── test/
│       ├── java/org/broadinstitute/barclay/
│       │   ├── argparser/               # Tests mirroring argparser package
│       │   ├── help/                    # Tests mirroring help package
│       │   └── utils/                   # Tests mirroring utils package
│       └── resources/                   # Test fixtures and data files
└── .github/workflows/tests.yml          # CI pipeline
```

## Package Responsibilities

### `argparser`
The core of the library. Defines annotations (`@Argument`, `@PositionalArguments`, `@ArgumentCollection`, etc.), the parsing engine (`CommandLineArgumentParser`), plugin support, and argument validation.

### `help`
Documentation generation via Javadoc doclets. Produces HTML docs, Bash tab-completion scripts, and WDL task definitions from annotated classes. Uses FreeMarker templates.

### `utils`
Small shared utilities (`JVMUtils`, `Pair`, `Utils`). Keep this minimal.

### `joptsimple`
A vendored/customized fork of jopt-simple. `BarclayOptionParser` extends jopt-simple's parser with Barclay-specific behavior.

## Conventions

- Test classes mirror the package structure of production code
- One public class per file, file named after the class
- Annotations are used extensively for argument definition and feature lifecycle
- Resources (templates, test data) live under corresponding `resources/` directories
