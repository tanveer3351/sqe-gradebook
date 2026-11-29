# Code Review Checklist

Used for the review of `feature/percentile-rank` (`Percentile.percentile(Student, Roster)`).

## Checklist

### 1. Correctness
- [ ] Does the code do what the method name and description claim, including at the lowest and highest values? (check `<` vs `<=`, `n` vs `n - 1`)
- [ ] Are edge cases handled: empty collection, single element, `null` arguments, an element that is not in the collection?
- [ ] Is integer vs floating-point division used correctly (is a cast needed before dividing)?
- [ ] Are the exception types appropriate (`IllegalArgumentException` for bad input) and are the messages clear?

### 2. Tests
- [ ] Is there at least one test for the normal case and one for every edge case in the list above?
- [ ] Do the tests assert the actual value (with a delta for `double`) instead of only checking that no exception was thrown?
- [ ] Is there a test for each boundary (lowest, highest, single element), not only for the middle?
- [ ] Do the tests fail when the code is wrong (would a one-character change such as `<` to `<=` be caught)?

### 3. Readability
- [ ] Do variable, method and class names explain themselves (no `s`, `r`, `c`, `x`)?
- [ ] Is there Javadoc on every public method, including parameters, return value and thrown exceptions?
- [ ] Are magic numbers (such as `100`) replaced with named constants?

### 4. Design
- [ ] Does the code fit the existing structure (static helper next to `Ranking`, uses `GradeBook.avgScores()` instead of recomputing averages)?
- [ ] Is there duplication that should be extracted (the same loop or calculation in two places)?
- [ ] Is encapsulation respected (no direct access to internal lists that are later modified)?
- [ ] Are objects compared correctly (`equals()` vs `==`, and does the class define `equals()` if value comparison is intended)?

### 5. Risk
- [ ] Can any input cause a crash or a wrong value without a warning (`NaN`, division by zero, `NullPointerException`)?
- [ ] Is performance acceptable (loops inside loops over the roster, repeated recalculation of averages)?
- [ ] Does the change keep existing behaviour and existing tests working (backwards compatibility)?

## Review of PR `feature/percentile-rank`

The first commit (`c03df5d`) was written with deliberate flaws and reviewed against the checklist as a stranger would read it. The behaviour was reproduced with a small probe program before commenting:

```text
top student percentile (expected 100.0): 50.0
empty roster (expected an exception): NaN
single-student roster (expected 100.0): 0.0
```

| # | Checklist item | Finding | Review comment type | Fixed in |
|---|---|---|---|---|
| 1 | Correctness | Off-by-one: the count is divided by `n` instead of `n - 1`, so the top student gets 50.0 in a two-student roster instead of 100.0. | Request change + suggestion block | `8cf6d93` |
| 2 | Correctness / Risk | Empty roster produces `NaN` (0.0 / 0) instead of an error. | Request change | `831ad04` |
| 3 | Correctness | A single-student roster returns 0.0 (and `n - 1` would be 0), and a student that is not in the roster is silently ranked. | Request change | `831ad04` |
| 4 | Readability | Single-letter names `s`, `r`, `g`, `c`, `x` hide the intent. | Request change | `d763b9c` |
| 5 | Readability | No Javadoc and a magic number `100`. | Request change | `d763b9c` |
| 6 | Tests | Only the lowest-student case is tested, so none of the defects above were caught. Question for the author: which test would have failed with the original code? | Question | `8cf6d93`, `831ad04` |

Suggestion block used for comment 1:

````text
```suggestion
        return (double) c / (r.getStudents().size() - 1) * 100;
```
````

### Review states

Review on GitHub: submit this table as **Request changes** with the six findings in the top-level summary, push the fix commits, accept the suggestion block for comment 1 through the UI, re-request review, and then **Approve**.

## Lessons Learned

- The most valuable item was the **edge-case question under Correctness** (empty, single, not in roster). Three of the six findings came from asking it, and none of them were visible from the one happy-path test.
- The **Tests** item showed that a test suite can be green while the code is wrong: the single existing test only exercised the one value that the off-by-one did not affect.
- Item to add next time: "Does every new public method have a test for `null` and for an out-of-range input?" It was only caught here because of the Correctness question.
