package edu.sqe.gradebook;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Negative tests N1 to N4 (students). */
class StudentValidationApiTest extends ApiTestBase {

    // N1 - EP (invalid class): unknown student
    @Test
    void unknownStudentReturns404() {
        given()
        .when().get("/students/S9999")
        .then()
            .statusCode(404)
            .contentType(JSON)
            .body("error", notNullValue());
    }

    // N2 - EP and BVA on length: wrong studentId formats
    @ParameterizedTest(name = "studentId \"{0}\" is rejected")
    @ValueSource(strings = {"1001", "S100", "S10001", "s1001", "S10A1"})
    void invalidStudentIdReturns400(String badId) {
        given().contentType(JSON).body(Map.of("studentId", badId, "name", "Ayesha Khan"))
        .when().post("/students")
        .then()
            .statusCode(400)
            .body("error", notNullValue());
    }

    // N3 - EP (invalid class): name missing
    @Test
    void missingNameReturns400AndMentionsName() {
        given().contentType(JSON).body(Map.of("studentId", "S1001"))
        .when().post("/students")
        .then()
            .statusCode(400)
            .body("error", containsString("name"));
    }

    // N4 - conflict: same studentId twice
    @Test
    void duplicateStudentIdReturns409() {
        addStudent("S1001", "Ayesha Khan");

        given().contentType(JSON).body(Map.of("studentId", "S1001", "name", "Someone Else"))
        .when().post("/students")
        .then()
            .statusCode(409)
            .body("error", notNullValue());
    }
}
