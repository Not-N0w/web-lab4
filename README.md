# Software Engineering Fundamentals — Lab 3

ITMO University | Variant 987

## Assignment

Develop a Gradle build script for the [Web Programming Lab 4](https://github.com/Not-N0w/web-lab4) application to automate compilation, testing, and packaging.

All configuration parameters must be stored in a separate properties file. The JAR manifest must include the application version and main class.

## Gradle Tasks

| Task | Description |
|------|-------------|
| `compile` | Compile project source files. |
| `build` | Run `compile` and package the application into an executable JAR. |
| `clean` | Remove compiled classes and temporary files. |
| `test` | Build the project and execute JUnit tests. |
| `doc` | Generate and package Javadoc, and add MD5 and SHA-1 checksums to the manifest. |
| `diff` | Check the working tree and automatically commit changes affecting predefined classes. |

## Additional Tasks

- Containerize the application using Docker.
- Implement unit tests using JUnit.
- Implement 15 automated functional tests using Selenium, covering authentication, input validation, point submission, result history, and pagination.

## Technologies

Java, Gradle, JUnit, Selenium WebDriver, Docker, Git, Javadoc.
