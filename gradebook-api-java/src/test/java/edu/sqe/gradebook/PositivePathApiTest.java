package edu.sqe.gradebook;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.instanceOf;

import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * One positive test per endpoint. Each asserts three layers:
 * status and Content-Type, shape (the fields exist with the right types),
 * and content (the right values). The full-schema check is added in Task 5.
 */
class PositivePathApiTest extends ApiTestBase {

    @Test
    void postStudentsCreatesStudent() {
        given().contentType(JSON).body(Map.of("studentId", "S1001", "name", "Ayesha Khan"))
        .when().post("/students")
        .then()
            .statusCode(201)                                  // layer 1
            .contentType(JSON)
            .body("studentId", instanceOf(String.class))      // layer 2
            .body("name", instanceOf(String.class))
            .body("average", instanceOf(Integer.class))
            .body("studentId", equalTo("S1001"))              // layer 3
            .body("name", equalTo("Ayesha Khan"))
            .body("average", equalTo(0));
    }

    @Test
    void getStudentsListsRegisteredStudents() {
        addStudent("S1001", "Ayesha Khan");
        addStudent("S1002", "Bilal Ahmed");

        given()
        .when().get("/students")
        .then()
            .statusCode(200)                                  // layer 1
            .contentType(JSON)
            .body("[0].studentId", instanceOf(String.class))  // layer 2
            .body("[0].average", instanceOf(Integer.class))
            .body("size()", equalTo(2))                       // layer 3
            .body("[0].studentId", equalTo("S1001"))
            .body("[1].name", equalTo("Bilal Ahmed"));
    }

    @Test
    void getStudentReturnsOneStudent() {
        addStudent("S1001", "Ayesha Khan");
        addScore("S1001", 70);

        given()
        .when().get("/students/S1001")
        .then()
            .statusCode(200)                                  // layer 1
            .contentType(JSON)
            .body("studentId", instanceOf(String.class))      // layer 2
            .body("name", instanceOf(String.class))
            .body("average", instanceOf(Integer.class))
            .body("studentId", equalTo("S1001"))              // layer 3
            .body("name", equalTo("Ayesha Khan"))
            .body("average", equalTo(70));
    }

    @Test
    void postScoreRecordsScoreAndReturnsAverage() {
        addStudent("S1001", "Ayesha Khan");

        given().contentType(JSON).body(Map.of("score", 85))
        .when().post("/students/S1001/scores")
        .then()
            .statusCode(201)                                  // layer 1
            .contentType(JSON)
            .body("studentId", instanceOf(String.class))      // layer 2
            .body("score", instanceOf(Integer.class))
            .body("average", instanceOf(Integer.class))
            .body("studentId", equalTo("S1001"))              // layer 3
            .body("score", equalTo(85))
            .body("average", equalTo(85));
    }

    @Test
    void gradeEndpointReturnsLetterForAverage() {
        addStudent("S1001", "Ayesha Khan");
        addScore("S1001", 85);
        addScore("S1001", 95);   // average 90

        given()
        .when().get("/students/S1001/grade")
        .then()
            .statusCode(200)                                  // layer 1
            .contentType(JSON)
            .body("studentId", instanceOf(String.class))      // layer 2
            .body("average", instanceOf(Integer.class))
            .body("letter", instanceOf(String.class))
            .body("studentId", equalTo("S1001"))              // layer 3
            .body("average", equalTo(90))
            .body("letter", equalTo("A"));
    }

    @Test
    void gradeScaleReturnsLetterForScore() {
        given().queryParam("score", 85)
        .when().get("/grade-scale")
        .then()
            .statusCode(200)                                  // layer 1
            .contentType(JSON)
            .body("score", instanceOf(Integer.class))         // layer 2
            .body("letter", instanceOf(String.class))
            .body("score", equalTo(85))                       // layer 3
            .body("letter", equalTo("B"));
    }
}
