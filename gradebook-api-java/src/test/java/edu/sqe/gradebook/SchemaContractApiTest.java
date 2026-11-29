package edu.sqe.gradebook;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.lessThan;

import org.junit.jupiter.api.Test;

/** Task 5 - layer 2 (full response schema) and a timing assertion. */
class SchemaContractApiTest extends ApiTestBase {

    @Test
    void studentListMatchesContractSchema() {
        addStudent("S1001", "Ayesha Khan");
        addScore("S1001", 85);
        addStudent("S1002", "Bilal Ahmed");

        given()
        .when().get("/students")
        .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/student-list.schema.json"));
    }

    @Test
    void studentListRespondsQuickly() {
        addStudent("S1001", "Ayesha Khan");

        // The limit is deliberately generous (1000 ms): shared CI machines and a
        // cold JVM can be slow, and a tight limit would make the test flaky.
        given()
        .when().get("/students")
        .then()
            .statusCode(200)
            .time(lessThan(1000L));
    }
}
