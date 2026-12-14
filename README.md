# JUnit 5 Basics

A beginner-friendly Java and Maven project demonstrating core **JUnit 5 (JUnit Jupiter)** unit testing concepts through a simple `MathUtils` utility class.

## Tech Stack

- **Java**: Java 8 (`JavaSE-1.8`)
- **Build Tool**: Apache Maven
- **Testing Framework**: JUnit Jupiter `5.14.5`
- **Test Runner Plugin**: `maven-surefire-plugin` `2.22.1`

## Project Structure

```text
junit-5-basics/
├── .gitignore
├── pom.xml
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── pavan/
    │               └── MathUtils.java
    └── test/
        └── java/
            └── com/
                └── pavan/
                    └── MathUtilsTest.java
```

## Implemented Methods (`MathUtils`)

Located in `src/main/java/com/pavan/MathUtils.java`:

| Method | Description |
| --- | --- |
| `add(int a, int b)` | Returns the sum of two integers |
| `subtraction(int a, int b)` | Returns the difference of two integers |
| `multiplication(int a, int b)` | Returns the product of two integers |
| `division(int a, int b)` | Returns the integer quotient of `a / b` |
| `calculateCircleArea(double radius)` | Computes the area of a circle (`Math.PI * radius * radius`) |

## JUnit 5 Concepts Covered (`MathUtilsTest`)

Located in `src/test/java/com/pavan/MathUtilsTest.java`:

- **Test Methods & Naming**: `@Test` and `@DisplayName` for readable test reports
- **Assertions**: `assertEquals`, `assertThrows` (verifying `ArithmeticException` on division by zero), and `fail`
- **Lifecycle Hooks**: `@BeforeAll`, `@BeforeEach`, `@AfterEach`, and `@AfterAll`
- **Test Instance Lifecycle**: `@TestInstance(TestInstance.Lifecycle.PER_METHOD)` (along with notes comparing `PER_METHOD` vs `PER_CLASS`)
- **Skipping & Conditional Examples**: `@Disabled` active test placeholder, plus reference examples for `@EnabledOnOs` and `Assumptions.assumeTrue`

## Getting Started

### Prerequisites

- Java Development Kit (JDK 8 or higher)
- Apache Maven (or an IDE with Maven support such as Eclipse / IntelliJ IDEA)

### Clone & Run Tests

```bash
git clone https://github.com/Pavanwagh7/junit-5-basics.git
cd junit-5-basics
mvn test
```

## Author

- **Pavan Wagh** — [GitHub](https://github.com/Pavanwagh7)
