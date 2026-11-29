# PEMDAS Compiler

[![CI](https://github.com/Enedir/pemdas-compiler/actions/workflows/ci.yml/badge.svg)](https://github.com/Enedir/pemdas-compiler/actions/workflows/ci.yml)
[![Maven Central](https://img.shields.io/maven-central/v/io.github.enedir26/pemdas-compiler)](https://central.sonatype.com/artifact/io.github.enedir26/pemdas-compiler)

A math expression compiler that solves school algebra problems **step by step**. For each step it returns the expression in plain notation and in LaTeX, plus a short explanation in Portuguese. It is the engine behind IFMath.

## Features

Each topic is handled by an *expert system* (`IExpertSystem`):

| Topic | Expert system |
|---|---|
| Linear equations | `linearequation.LinearEquationExpertSystem` |
| Numeric value of a polynomial | `polynomial.numericvalue.PolynomialNumericValueExpertSystem` |
| Polynomial addition and subtraction | `polynomial.addandsub.PolynomialAddAndSubExpertSystem` |
| Polynomial multiplication | `polynomial.multiplication.PolynomialMultiplicationExpertSystem` |
| Notable products | `notableproduct.notableproducts.NotableProductsExpertSystem` |
| Factoring (common factor, grouping, difference of two squares, perfect square/cube trinomials, second-degree trinomial) | `notableproduct.fatoration.FatorationExpertSystem` |

All classes live under `br.ifmath.compiler.domain.expertsystem`.

## Usage

### Dependency

Maven:

```xml
<dependency>
    <groupId>io.github.enedir26</groupId>
    <artifactId>pemdas-compiler</artifactId>
    <version>1.1.0</version>
</dependency>
```

Gradle:

```groovy
implementation 'io.github.enedir26:pemdas-compiler:1.1.0'
```

Requires Java 8 or newer.

> **Coordinates changed in 1.1.0.** Version 1.0 was published as `io.github.enedir:pemdas-compiler`, which will not get new releases. From 1.1.0 on, use `io.github.enedir26:pemdas-compiler`. The Java packages (`br.ifmath.compiler...`) did not change, so updating the dependency is enough.

### Example

```java
import br.ifmath.compiler.application.Compiler;
import br.ifmath.compiler.application.ICompiler;
import br.ifmath.compiler.domain.expertsystem.AnswerType;
import br.ifmath.compiler.domain.expertsystem.IAnswer;
import br.ifmath.compiler.domain.expertsystem.Step;
import br.ifmath.compiler.domain.expertsystem.linearequation.LinearEquationExpertSystem;

ICompiler compiler = new Compiler();
IAnswer answer = compiler.analyse(new LinearEquationExpertSystem(), AnswerType.BEST, "3x - 4 = 2x + 6");

for (Step step : answer.getSteps()) {
    System.out.println(step.getMathExpression());   // 3x - 2x = 4 + 6
    System.out.println(step.getLatexExpression());  // the same step in LaTeX
    System.out.println(step.getReason());           // explanation of the step
}
```

Invalid input throws `UnrecognizedLexemeException`, `UnrecognizedStructureException` or `InvalidAlgebraicExpressionException`. To get the numeric value of a polynomial, use `ICompiler.analyseNumeric(...)` and pass the variable values.

## Building

You only need a JDK (8 or newer). The Maven Wrapper downloads the right Maven version.

```bash
./mvnw verify      # compile and run the tests
./mvnw install     # also install the jar into the local ~/.m2 repository
```

On Windows, use `mvnw.cmd`.

The default build does not need a GPG key. Sources, javadoc and signing only run in the `release` profile:

```bash
./mvnw -P release -Dgpg.skip verify   # build the -sources and -javadoc jars without signing
```

## Releasing (maintainers)

Artifacts go to Maven Central through the [Central Portal](https://central.sonatype.com) with the `central-publishing-maven-plugin`.

1. One-time setup: in the repository settings, add these secrets:
   - `MAVEN_CENTRAL_USERNAME` and `MAVEN_CENTRAL_PASSWORD`: the user token generated at central.sonatype.com → *View Account* → *Generate User Token*.
   - `GPG_PRIVATE_KEY`: output of `gpg --armor --export-secret-keys <key-id>`. The public key must be on a keyserver, e.g. `gpg --keyserver keys.openpgp.org --send-keys <key-id>`.
   - `GPG_PASSPHRASE`: the passphrase of that key.
2. Create a GitHub Release with a tag like `v1.1.0`. The [release workflow](.github/workflows/release.yml) sets the project version from the tag and runs `./mvnw -P release deploy`.
3. The deployment is uploaded with `autoPublish=false`. Check it in the Central Portal (*Deployments*) and click **Publish**.

To publish from your machine instead, put a `central` server with the token in `~/.m2/settings.xml` and run `./mvnw -P release deploy`.

## License

[Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
