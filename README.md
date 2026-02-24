# AssertJ Exercises

Educational Java project to learn and practice **AssertJ**, a fluent and expressive assertion library for JUnit tests.

## Objective

- Replace traditional JUnit assertions with more readable and powerful AssertJ syntax
- Master common AssertJ features through practical exercises
- Improve test readability and expressiveness

## Exercises Covered

1. **Equality & Inequality**  
   Assert that two integers are equal / not equal

2. **Reference Equality**  
   Assert same object reference vs different references

3. **Array Equality**  
   Assert two int arrays are identical (same content and order)

4. **List Assertions**
    - Verify exact order of inserted elements
    - Verify elements exist regardless of order
    - Verify an element appears exactly once
    - Verify an element is missing

5. **Map Assertions**  
   Verify a key exists in a Map

6. **Exception Testing**  
   Trigger `ArrayIndexOutOfBoundsException` and assert it is thrown

7. **Optional Assertions**  
   Create an empty Optional and assert it is empty

## Project Structure (Maven/Gradle recommended)
```text
assertj-exercises/
├── pom.xml (or build.gradle)
└── src/
├── main/java/
│   └── (support classes if needed)
└── test/java/
└── AssertJExercisesTest.java   # all exercises in one test class
```
## Technologies

- Java 17+
- JUnit 5
- AssertJ (core)
- Maven or Gradle for dependency management

## How to Run Tests

```bash
# Maven
mvn test

# Gradle
gradle test
```
### Key AssertJ Features Demonstrated

```text
assertThat(actual).isEqualTo(expected)
isSameAs() / isNotSameAs()
containsExactly() / containsExactlyInAnyOrder()
hasSize(1) / doesNotContain()
containsKey()
isThrownBy() / hasMessageContaining()
isEmpty() (for Optional)
```