# Lab 1 — Software Development Workflow and QA Involvement

## Purpose

This document explains the software development workflow used in the GradeBook project and identifies where the Quality Assurance (QA) engineer contributes at each stage.

## Workflow

**Idea → Issues → Branch → Pull Request (PR) → Review → Merge → Continuous Integration (CI) → Release**

## Workflow Stages and QA Responsibilities

### 1. Idea
A feature request, improvement, or defect is identified.

**QA involvement:** Help clarify requirements, identify possible edge cases, and determine how the feature can be tested.

### 2. Issues
The idea is recorded as a GitHub issue with a clear description, requirements, and acceptance criteria.

**QA involvement:** Check that requirements are understandable, specific, and testable. Apply relevant labels such as `bug`, `enhancement`, or `testing`.

### 3. Branch
A separate Git branch is created for the feature or bug fix, keeping changes isolated from `main`.

**QA involvement:** Review the planned change and identify relevant test scenarios before implementation begins.

### 4. Pull Request (PR)
The developer submits a pull request to propose merging the branch into `main` and links the related issue.

**QA involvement:** Check the linked issue, confirm that appropriate tests are included, and verify that the change meets its acceptance criteria.

### 5. Review
Team members examine the code, tests, and documentation and provide feedback.

**QA involvement:** Review test coverage, look for missing edge cases, and report potential defects or quality risks.

### 6. Merge
After the required approvals and checks, the pull request is merged into `main`.

**QA involvement:** Confirm that review feedback has been addressed and required checks have passed before the change is accepted.

### 7. Continuous Integration (CI)
Automated workflows run configured checks, such as compiling the Java code and executing tests.

**QA involvement:** Examine test results, investigate failures, and help ensure that changes do not break existing functionality.

### 8. Release
A tested and approved version is prepared for delivery or use.

**QA involvement:** Verify that the planned release checks have passed, review known defects, and confirm that the delivered version meets the agreed requirements.

## Conclusion

QA contributes throughout the development workflow, not only after coding is complete. Early involvement helps prevent defects, improve test coverage, and maintain the quality of the GradeBook project.

---

# Lab 2 — Branching, Commits and Pull Requests

## Task 3: Merge Conflict (feature/rename-field-a vs feature/rename-field-b)

### What caused the conflict
Two branches were created from the same `main` commit and both edited the **same line** of `Student.java` (the `rollNo` field):

| Branch | Pull Request | Change |
|---|---|---|
| `feature/rename-field-a` | PR #7 "rename feild as roll_no" | Renamed the field to `roll_no` |
| `feature/rename-field-b` | PR #8 "rename field to id_number" | Renamed the same field to `id_number` |

Git cannot decide which rename is correct when two branches change the same line differently, so it stops the merge and marks the file with conflict markers.

### How it was resolved
1. PR #7 was merged into `main` first (no conflict, because `main` had not changed).
2. PR #8 then reported a conflict with `main`.
3. The conflict was resolved locally on the second branch, not on `main`:
   - `git checkout feature/rename-field-b`
   - `git merge main` (Git reports `CONFLICT (content)` in `Student.java`)
   - Open the file, choose the intended line between `<<<<<<<`, `=======` and `>>>>>>>`, and delete the markers
   - `git add` the file and `git commit` (this is merge commit `eb90730`, "Merge branch 'main' into feature/rename-field-b")
   - `git push`, after which PR #8 became mergeable and was squash-merged.

### Lesson
Resolving the conflict on the feature branch keeps `main` clean and lets the tests run on the merged result before the PR is merged. A conflict is also a signal that two people (or two branches) are changing the same responsibility; renames in particular should be agreed and merged first.

## Task 4: Commit Hygiene Audit

### `git log --oneline` (last 10 commits on `main` before this lab)
```
f1d4104 Lab11/coverage analysis (#30)
9c68e98 Lab11/coverage analysis (#29)
26a7abf Lab11/coverage analysis (#28)
2e9a777 Feature/sonarqube static analysis (#27)
78e8b27 Add sonar-project.properties for SonarCloud configuration (#26)
8acea38 Add SonarQube CI workflow for build process (#25)
b3c748f Revise feature request issue template (#24)
4f03756 Lab1/workflow and templates (#23)
60f9217 Fix/GitHub actions workflow (#22)
1a71f3c Updated workflow (#21)
```

### Two weakest messages rewritten (Conventional Commits)

| Original | Rewritten | Why it is better |
|---|---|---|
| `Updated workflow (#21)` | `ci(workflow): update Java test workflow` | The original does not say which workflow or what changed (the diff only touched `.github/workflows/java-tests.yml`). The rewrite names the type (`ci`), the scope, and the action, so the history can be searched for CI changes. |
| `Lab11/coverage analysis (#28)` | `docs(coverage): add baseline coverage notes and enforce 85% line coverage in CI` | The original names a lab, not a change. That commit added `docs/coverage-notes.md`, screenshots and a coverage step in `build.yml`; the rewrite describes both parts and uses the `docs` type. |

The three consecutive `Lab11/coverage analysis` commits (#28, #29, #30) are also a hygiene problem: identical messages make it impossible to tell them apart in `git log`.

## Task 5: Rebase Practice

Branch `feature/interactive-rebase-practice` was created with four small, messy commits:

```
wip
fix typo
more fixes
done
```

They were squashed with `git rebase -i main` (mark the first commit `pick`, the other three `squash`/`fixup`) into one clean commit with a Conventional Commits message, so the pull request contains a single reviewable change:

```
docs(gradebook): document save_to_file and its error handling
```

Rebase rewrites commit hashes, so it is only safe on a branch that has not been shared. Never rebase `main`.
