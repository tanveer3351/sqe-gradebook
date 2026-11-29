package edu.sqe.gradebook;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Test N9 - BVA on the grade bands, plus invalid query parameters. */
class GradeScaleApiTest extends ApiTestBase {

    @ParameterizedTest(name = "score {0} is grade {1}")
    @CsvSource({"0,F", "59,F", "60,D", "69,D", "70,C", "79,C",
                "80,B", "89,B", "90,A", "100,A"})
    void gradeBandBoundaries(int score, String letter) {
        given().queryParam("score", score)
        .when().get("/grade-scale")
        .then().statusCode(200).body("letter", equalTo(letter));
    }

    @ParameterizedTest(name = "score {0} is rejected")
    @ValueSource(ints = {-1, 101})
    void scoresOutsideRangeReturn400(int score) {
        given().queryParam("score", score)
        .when().get("/grade-scale")
        .then()
            .statusCode(400)
            .contentType(JSON)
            .body("error", notNullValue());
    }

    @ParameterizedTest(name = "score parameter \"{0}\" is rejected")
    @ValueSource(strings = {"abc", "85.5"})
    void nonNumericScoreReturns400(String raw) {
        given().queryParam("score", raw)
        .when().get("/grade-scale")
        .then()
            .statusCode(400)
            .body("error", notNullValue());
    }

    @org.junit.jupiter.api.Test
    void missingScoreParameterReturns400() {
        given()
        .when().get("/grade-scale")
        .then()
            .statusCode(400)
            .body("error", notNullValue());
    }
}
