# Product Overview

Barclay is a Java library for annotating, parsing, validating, and generating documentation for command-line options. It is developed by the Broad Institute and used as a foundational component in tools like GATK.

## Key Capabilities

- Annotation-driven command-line argument definition (`@Argument`, `@PositionalArguments`, `@ArgumentCollection`)
- Argument parsing with validation (type coercion, mutual exclusion, required/optional, min/max values)
- Plugin discovery and integration via `CommandLinePluginDescriptor`
- Auto-generated help/documentation via Javadoc doclets (HTML, Bash tab-completion, WDL)
- Support for tagged arguments and argument expansion from files
- Feature lifecycle annotations: `@BetaFeature`, `@ExperimentalFeature`, `@DeprecatedFeature`

## Downstream Consumers

This is a library (published to Maven Central and Artifactory). It is consumed as a dependency by other Broad Institute projects such as GATK and Picard. Changes must maintain backward compatibility.

## License

BSD 3-Clause
