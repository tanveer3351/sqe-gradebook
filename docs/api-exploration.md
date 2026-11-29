# API Exploration Notes (Lab 12, Task 2)

Manual exploration of the GradeBook API before automating it. Start the service with:

```bash
cd gradebook-api-java
mvn spring-boot:run
```

Every request below is sent with `curl -i` (or the same call in Postman). The **Expected** column comes from the API contract in the lab. Fill in **Actual status** and **Actual body** from your own run and mark any surprise in the last column.

> The Actual columns are empty on purpose: these notes were prepared without running the server, and they must contain what the service really returned.

| # | Request | Expected | Actual status | Actual body | Surprise? |
|---|---|---|---|---|---|
| 1 | `POST /students` `{"studentId":"S1001","name":"Ayesha Khan"}` | 201, student JSON with `studentId`, `name`, `average` = 0 | | | |
| 2 | `POST /students/S1001/scores` `{"score":85}` | 201, `{studentId, score, average}` with average 85 | | | |
| 3 | `POST /students/S1001/scores` `{"score":90}` | 201, average 88 (mean 87.5 rounds up) | | | |
| 4 | `GET /students` | 200, JSON array with one student | | | |
| 5 | `GET /students/S1001` | 200, student JSON | | | |
| 6 | `GET /students/S1001/grade` | 200, `{studentId, average, letter}` with letter B | | | |
| 7 | `GET /grade-scale?score=85` | 200, `{score, letter}` with letter B | | | |
| 8 | `GET /grade-scale?score=80` | 200, letter **B** (80 is the first B score) | | | |
| 9 | `POST /students` `{"studentId":"1001","name":"Bad Id"}` (invalid id) | 400 and `{"error": ...}` | | | |
| 10 | `POST /students/S1001/scores` `{"score":101}` | 400 and `{"error": ...}` | | | |
| 11 | `GET /students/S9999` | 404 and `{"error": ...}` | | | |
| 12 | `POST /students` twice with `S1001` | second call 409 | | | |
| 13 | `GET /grade-scale?score=abc` | 400 and `{"error": ...}` | | | |

## Things to look at while exploring

- Compare the JSON of request 1 (and 4, 5) with the contract: a student must have exactly three fields, `studentId`, `name` and `average`.
- Request 8 is a grade-band edge (79/80). Reading `GradebookService.letterGrade()` suggests the comparison for B may not include 80, so check it carefully.
- Check the `Content-Type` header on every response, not only the status code.

These observations feed the automated tests in `gradebook-api-java/src/test/java/edu/sqe/gradebook/`.
