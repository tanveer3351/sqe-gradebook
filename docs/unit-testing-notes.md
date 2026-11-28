# Unit Testing Notes

## Task 5 — Test Output Comparison

This project uses Java with JUnit 5. The JUnit Console Launcher is used to execute the test suite.

### 1. Detailed Test Output

Command used:

```text
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute --class-path out --scan-class-path
```

The detailed output displays the test classes, individual test methods, and their execution status.

**When to use:**
Detailed output is useful during development and debugging because it helps identify exactly which test case passed or failed.

### 2. Short Test Output

The JUnit test summary provides a concise overview of the test execution, including the number of tests found, started, successful, and failed.

Example summary:

```text
Test run finished
[ tests found ]
[ tests started ]
[ tests successful ]
[ tests failed ]
```

**When to use:**
Short output is useful for quickly checking the overall result of the test suite and is suitable for CI environments where the main requirement is to determine whether the tests passed or failed.

### 3. Comparison

Detailed output provides more information about individual test cases and is preferred when investigating failures.

Short output provides a quick summary of the overall test result and is preferred for routine verification and continuous integration.

### 4. Test Naming Convention

The project follows a consistent Java test-class naming convention using the `Test` prefix, for example:

* `TestClassAverage.java`
* `TestSaveToFile.java`
* `TestScoreCount.java`
* `TestAddScoreParameterized.java`

This makes test classes easy to identify and maintain.

### Conclusion

Using consistent test execution and naming practices improves the maintainability of the test suite and makes the project easier to integrate with a CI pipeline.

---

## Lab 7 Additional Notes

### 5. Test Fixtures and Lifecycle Scopes

| Annotation | Runs | Used in | When it is appropriate |
|---|---|---|---|
| `@BeforeEach` | Before every test method | `TestClassAverage`, `TestAddScoreParameterized` | Cheap, mutable test data (a fresh `Roster`, `GradeBook` or `Student`). Every test gets its own object, so tests cannot affect each other and can run in any order. |
| `@BeforeAll` | Once before all tests in the class | `testLetterGradeBVA` | Expensive or read-only setup (for example opening a resource or building constants). Not suitable for state that tests modify, because changes would leak between tests. |

### 6. Empty Roster Decision

`Roster.class_average()` returns `0` for an empty roster instead of throwing an exception. This matches `GradeBook.avgScores()`, which also returns `0` for a student with no scores, and keeps reports and file output from failing on an empty class. The decision is covered by `testClassAverageEmptyRoster`, together with the single-student and multiple-student tests.

### 7. Mocking File I/O

`GradeBook` writes through the `GradeBookFileWriter` interface instead of calling file APIs directly. `TestSaveToFile` replaces the writer with a Mockito mock, so no real file is created:

* The success test verifies that `write("grades.txt", expectedContent)` was called with the expected CSV content.
* The failure test makes the mock throw `IOException` and asserts that `save_to_file()` throws the custom `GradeBookIOError` instead of leaking the raw exception.

`TestDefaultGradeBookFileWriter` tests the real writer separately, so the mocked and real behaviour are both covered.

### 8. Parameterized Edge Cases

`TestAddScoreParameterized` uses `@ParameterizedTest(name = "{0}")` with a `@MethodSource`, so every case has a readable display name (for example `valid score - 0` or `invalid score - below 0`) and several single-purpose tests are consolidated into one method.

### 9. Build Configuration (Maven Surefire equivalent)

This project is built with plain `javac` and the JUnit Platform console launcher (jars in `lib/`) instead of Maven, so there is no Surefire plugin. The equivalent configuration lives in `.github/workflows/java-tests.yml`: it compiles `src/gradebook/*.java` and `tests/*.java` into `out/`, then runs `--scan-class-path`. Test classes follow the `Test*.java` naming pattern, and the same steps run for every push and pull request.
