package edu.sqe.gradebook;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;
import org.junit.jupiter.api.Test;

class ScoreApiTest extends ApiTestBase {
    @Test
    void recordingSecondScoreUpdatesAverage() {
        addStudent("S1001", "Ayesha Khan");
        addScore("S1001", 80);

        given().contentType(JSON).body(Map.of("score", 90))
        .when().post("/students/S1001/scores")
        .then()
            .statusCode(201)                          // layer 1: status
            .contentType(JSON)                        // layer 1: header
            .body("studentId", equalTo("S1001"))      // layer 3: content
            .body("score", equalTo(90))
            .body("average", equalTo(85));            // (80 + 90) / 2
    }
}
