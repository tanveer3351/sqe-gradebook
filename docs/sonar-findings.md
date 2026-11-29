
# SonarCloud Findings Report

## Project Information
- Project: sqe-gradebook
- Branch: main
- Analysis Tool: SonarCloud

## Issue Summary

After reviewing the SonarCloud Issues page with all filters cleared, no issues were reported.

| Finding Category | Count |
|---|---:|
| Blocker | 0 |
| High | 0 |
| Medium | 0 |
| Low / Info | 0 |
| Security | 0 |
| Reliability | 0 |
| Maintainability | 0 |
| **Total Open Issues** | **0** |

## Triage Results

No issues were available for triage. Therefore, no rule names, file locations, line numbers, or risk explanations could be recorded.

## Conclusion

The current SonarCloud analysis reports zero open issues. The project has a Passed Quality Gate, indicating that it satisfies the configured quality conditions.

---

## Fixes Made After the First Scan (Lab 10, Tasks 3–5)

SonarCloud reported no open issues on `main`, so no Bug or Vulnerability needed fixing. Following the lab instructions ("if none exist, introduce and then fix one realistic example"), one example was introduced and fixed, and several maintainability problems that would normally be reported as code smells were cleaned up.

### Task 3 – Introduced and fixed defect

| Commit | Change |
|---|---|
| `f8349b7` `chore(sonar): introduce swallowed IOException in save_to_file (java:S1148) …` | `save_to_file()` was changed to call `e.printStackTrace()` instead of throwing. The caller never learns that the file was not written. This commit intentionally fails `TestSaveToFile` (55 pass / 1 fails). |
| `b44ea75` `fix(gradebook): wrap IOException in GradeBookIOError instead of swallowing it (java:S1148)` | The `GradeBookIOError` is thrown again with the original exception as the cause. Full suite: 56 pass / 0 fail. |

The first commit exists only to show the before/after for the lab; because the project squash-merges pull requests, `main` never contains the failing state.

### Task 4 – Code smells reduced

| # | Smell | Fix | Commit |
|---|---|---|---|
| 1 | Magic numbers for the grade cut-offs (90 / 80 / 70 / 60) in `letterGrade()` | Named constants `GRADE_A_MIN` … `GRADE_D_MIN` | `2022839` |
| 2 | Magic numbers 1 and 6 for the score count in `addScore()` and `validateScoreCount()`, repeated in two places | `MIN_SCORES` and `MAX_SCORES` | `9ac5b6e` |
| 3 | Duplicated score range check (`score < 0 \|\| score > 100`) in `validateScore()` and `letterGrade()` | Private helper `checkScoreRange()` using `MIN_SCORE` / `MAX_SCORE` | `5fc9b30` |
| 4 | Magic number 50 and an inline regular expression in `validateName()` | `MAX_NAME_LENGTH` and `NAME_PATTERN` constants | `2d0405d` |
| 5 | Fully qualified `java.io.IOException` and the string `"Student cannot be null"` repeated twice | Normal import and the `STUDENT_NULL_MESSAGE` constant | `bf94ecb` |

All 56 existing tests passed after every commit, so behaviour was not changed.

### Task 5 – Re-scan

The Quality Gate re-scan runs automatically in the `Build` workflow (`.github/workflows/build.yml`) when the pull request is opened. Take the "before" and "after" Dashboard screenshots from SonarCloud for this pull request and save them in `docs/screenshots/`.

### Not changed on purpose

`save_to_file()` and `class_average()` use snake_case names. Sonar's Java naming rule (`java:S100`) would normally flag them, but they are called from the existing tests and documentation, so renaming them was left for a separate change.
