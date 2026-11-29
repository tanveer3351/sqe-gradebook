# TDD Log — `Ranking.rankStudents(Roster)`

Branch: `feature/rank-students-tdd`

Feature: return the students of a roster sorted by average score (highest first). Students with equal averages are ordered alphabetically by name.

Each phase was committed separately. "Red" means the new test was run and failed, "Green" means the minimum code was added and the new test passed, "Refactor" means the structure was improved while the tests stayed green. The test runs below were executed with `javac` and the JUnit console launcher.

## Cycles

| Cycle | Behaviour under test | Red | Green | Refactor |
|---|---|---|---|---|
| 1 | Empty roster returns an empty list | `8aca746` (1 failed) | `4815034` | none needed (trivial) |
| 2 | Single student is returned | `2a80286` (1 failed) | `78ad78d` | `4452045` |
| 3 | Three distinct averages sorted descending | `7f16f17` (1 failed) | `a41ea31` | `7ee6789` |
| 4 | Equal averages ordered by name | `1af94ee` (1 failed) | `7526859` | `d343abd` |
| 5 | Own edge case: tie-break ignores upper/lower case | `dbab207` (1 failed) | `c4c217c` | `44251a8` |

### Cycle 1 — empty roster
Red: `rankStudents` was a stub that threw `UnsupportedOperationException`, so the test failed cleanly instead of failing to compile. Green: return an empty list (literally the minimum).

### Cycle 2 — single student
Red: the roster has one student and the empty-list stub fails. Green: return a copy of the roster's students. This is not yet a general solution, which is fine at this stage. Refactor: documented that a new list is returned and the roster's own list is not modified.

### Cycle 3 — descending sort
Red: three students (averages 95, 75, 50) added in the order 50, 95, 75. Green: sort the copy with a comparator on `GradeBook.avgScores()`. Refactor: the repeated "create a student and add scores" code in the tests was extracted into a `studentWith(...)` helper.

### Cycle 4 — tie-breaking
Red: "Sara" (80, 90) and "Ali" (85, 85) both average 85 and were added Sara first; the stable sort kept that order, so the test failed. Green: chain `.thenComparing(Student::getName)`. Refactor: the **entire** suite from all labs was re-run (60 tests, 0 failures) and the comparator was extracted into `rankingOrder()`.

**Regressions:** none. The full suite passed after every phase (56 existing tests before this lab, 61 after).

### Cycle 5 — own edge case: name case
Edge case: names are compared with natural `String` ordering, which puts every upper-case letter before every lower-case one, so "Zara" would rank before "adnan" when their averages are equal. Red: this test failed. Green: compare names with `String.CASE_INSENSITIVE_ORDER`. Refactor: documentation updated, full suite re-run (61 tests, 0 failures).

Note: the roster in this project does not reject students without scores, so a student with no scores has an average of 0 and ranks last (or alphabetically among other 0-average students). That case already passed without new code, so it was not used as a Red step.

## Retrospective

Writing the tests first forced me to decide the exact behaviour (empty roster, ties, copy instead of in-place sort) before I thought about the implementation. Because each Green step was the smallest possible change, the code grew in clear steps: stub, copy, sort, tie-break. The tie-break cycle showed the value of the Red step, since the failing test proved that the stable sort alone did not satisfy the rule. The case-sensitivity bug in cycle 5 was something I would probably not have noticed if I had written the comparator first and tests afterwards. Having a passing test suite also made the refactors (helper method, extracted comparator) low-risk.

Note: if the pull request is squash-merged, the commit hashes above refer to the commits on the feature branch, which stay visible in the pull request.
