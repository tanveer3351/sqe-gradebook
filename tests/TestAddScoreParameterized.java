import gradebook.GradeBook;
import gradebook.Student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class TestAddScoreParameterized {

    private GradeBook gradeBook;
    private Student student;

    @BeforeEach
    void setUp() {
        gradeBook = new GradeBook();
        student = new Student("Ali Khan", "S001");

        gradeBook.addStudent(student);
    }

    static Stream<Arguments> addScoreCases() {

        return Stream.of(

            // Valid score at lower boundary
            Arguments.of(
                "valid score - 0",
                0.0,
                false,
                false,
                false
            ),

            // Valid score at upper boundary
            Arguments.of(
                "valid score - 100",
                100.0,
                false,
                false,
                false
            ),

            // Invalid score below 0
            Arguments.of(
                "invalid score - below 0",
                -1.0,
                true,
                false,
                false
            ),

            // Invalid score above 100
            Arguments.of(
                "invalid score - above 100",
                101.0,
                true,
                false,
                false
            ),

            // Student is not registered
            Arguments.of(
                "unregistered student",
                50.0,
                true,
                true,
                false
            ),

            // More than 6 scores
            Arguments.of(
                "more than 6 scores",
                50.0,
                true,
                false,
                true
            )
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("addScoreCases")
    void testAddScoreEdgeCases(
            String testName,
            double score,
            boolean shouldThrow,
            boolean unregistered,
            boolean maximumScores
    ) {

        final Student testStudent;

        if (unregistered) {
            testStudent = new Student("Unregistered", "S999");
        } else {
            testStudent = student;
        }

        if (maximumScores) {
            for (int i = 0; i < 6; i++) {
                student.addScore(50);
            }
        }

        final int scoreCountBefore = testStudent.getScores().size();

        if (shouldThrow) {

            assertThrows(
                IllegalArgumentException.class,
                () -> gradeBook.addScore(testStudent, score)
            );

            // A rejected score must not be stored.
            assertEquals(scoreCountBefore, testStudent.getScores().size());

        } else {

            gradeBook.addScore(testStudent, score);

            // The accepted score must really be stored, not just "no exception".
            assertEquals(scoreCountBefore + 1, student.getScores().size());
            assertEquals(score, student.getScores().get(scoreCountBefore));
        }
    }
}