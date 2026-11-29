package edu.sqe.gradebook;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Negative and boundary tests N5 to N7 (scores and grade). */
class ScoreValidationApiTest extends ApiTestBase {

    // N5 - BVA (range edges): -1 and 101 rejected, 0 and 100 accepted
    @ParameterizedTest(name = "score {0} returns {1}")
    @CsvSource({"-1,400", "0,201", "100,201", "101,400"})
    void scoreBoundaries(int score, int expectedStatus) {
        addStudent("S1001", "Ayesha Khan");

        given().contentType(JSON).body(Map.of("score", score))
        .when().post("/students/S1001/scores")
        .then().statusCode(expectedStatus);
    }

    // N6 - BVA (limit of 5): five scores accepted, the sixth rejected
    @Test
    void sixthScoreIsRejected() {
        addStudent("S1001", "Ayesha Khan");

        for (int i = 1; i <= 5; i++) {
            given().contentType(JSON).body(Map.of("score", 50 + i))
            .when().post("/students/S1001/scores")
            .then().statusCode(201);
        }

        given().contentType(JSON).body(Map.of("score", 60))
        .when().post("/students/S1001/scores")
        .then()
            .statusCode(400)
            .body("error", notNullValue());
    }

    // N7 - state-based: grade requested before any score exists
    @Test
    void gradeWithoutScoresReturns400() {
        addStudent("S1001", "Ayesha Khan");

        given()
        .when().get("/students/S1001/grade")
        .then()
            .statusCode(400)
            .body("error", notNullValue());
    }

    @Test
    void scoreForUnknownStudentReturns404() {
        given().contentType(JSON).body(Map.of("score", 70))
        .when().post("/students/S9999/scores")
        .then().statusCode(404);
    }

    @Test
    void missingScoreFieldReturns400() {
        addStudent("S1001", "Ayesha Khan");

        given().contentType(JSON).body(Map.of("points", 70))
        .when().post("/students/S1001/scores")
        .then().statusCode(400);
    }
}
